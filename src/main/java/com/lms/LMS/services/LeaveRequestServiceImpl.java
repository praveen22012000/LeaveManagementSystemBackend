package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeaveRequestDto;
import com.lms.LMS.dto.response.LeaveRequestResponseDto;
import com.lms.LMS.entities.*;
import com.lms.LMS.enums.LeaveStatus;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.LeaveRequestMapper;
import com.lms.LMS.repositories.*;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Holiday;
import com.lms.LMS.entities.CompanyWeeklyOff;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LeaveRequestServiceImpl implements LeaveRequestService {
        private final LeaveRequestRepository leaveRequestRepository;
        private final LeaveRequestCcRepository leaveRequestCcRepository;
        private final LeaveTypeRepository leaveTypeRepository;
        private final EmployeeRepository employeeRepository;
        private final LeaveRequestMapper leaveRequestMapper;
        @Autowired(required = false)
        private JavaMailSender mailSender;
        private final EmailRepository emailRepository;
        private final HolidayRepository holidayRepository;
        private final CompanyWeeklyOffRepository companyWeeklyOffRepository;
        private final LeaveNotificationConfigRepository notificationConfigRepository;

        @Override
        @Transactional
        public LeaveRequestResponseDto createLeaveRequest(LeaveRequestDto dto, String userEmail) {
                System.out.println("Starting createLeaveRequest for user: " + userEmail);
                System.out.println("DTO: " + dto);

                // Validate date range
                if (dto.getStartDate().isAfter(dto.getEndDate())) {
                        throw new InvalidParameterException(ValidationMessage.INVALID_DATE_RANGE);
                }

                // Validate half-day type
                if (dto.getHalfDay() && dto.getHalfDayType() == null) {
                        throw new InvalidParameterException(ValidationMessage.HALF_DAY_TYPE_REQUIRED);
                }

                // Manual validation for recipients (removed from DTO)
                if (dto.getToEmailEmployeeId() == null) {
                        throw new InvalidParameterException("To email employee ID is required");
                }
                if (dto.getCcEmailEmployeeIds() == null || dto.getCcEmailEmployeeIds().isEmpty()) {
                        throw new InvalidParameterException("At least one CC email employee ID is required");
                }

                // Validate leave type exists
                LeaveType leaveType = leaveTypeRepository.findById(dto.getLeaveTypeId())
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                ValidationMessage.LEAVE_TYPE_NOT_FOUND));

                // Fetch employee from authenticated user's email
                Employee employee = employeeRepository.findByEmail(userEmail)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                ValidationMessage.EMPLOYEE_ID_NOT_FOUND));

                // Lookup notification configuration for the employee's company
                LeaveNotificationConfig config = notificationConfigRepository
                                .findByCompanyIdAndIsActiveTrue(employee.getCompany().getId())
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                ValidationMessage.NOTIFICATION_CONFIG_NOT_CONFIGURED));

                // Validate to_email employee exists by ID and has configured role
                Employee toEmailEmployee = employeeRepository.findById(dto.getToEmailEmployeeId())
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "TO email employee not found with ID: " + dto.getToEmailEmployeeId()));

                if (!hasRole(toEmailEmployee, config.getToRole().getName())) {
                        throw new InvalidParameterException(
                                        "To email employee must have " + config.getToRole().getName() + " role");
                }

                // Get list of allowed CC role names from configuration
                List<String> allowedCcRoles = config.getCcRoles().stream()
                                .map(cc -> cc.getCcRole().getName())
                                .collect(Collectors.toList());

                // Validate cc_email employees exist by IDs and have one of the configured roles
                List<Employee> ccEmployees = new ArrayList<>();
                for (Long ccEmployeeId : dto.getCcEmailEmployeeIds()) {
                        Employee ccEmployee = employeeRepository.findById(ccEmployeeId)
                                        .orElseThrow(() -> new ResourceNotFoundException(
                                                        "CC email employee not found with ID: " + ccEmployeeId));

                        if (ccEmployee.getRole() == null) {
                                throw new InvalidParameterException(
                                                "CC employee with ID " + ccEmployeeId + " has no roles assigned");
                        }

                        boolean hasAllowedRole = ccEmployee.getRole().stream()
                                        .anyMatch(role -> allowedCcRoles.contains(role.getName()));

                        if (!hasAllowedRole) {
                                throw new InvalidParameterException(
                                                "CC employee with ID " + ccEmployeeId
                                                                + " must have one of these roles: "
                                                                + String.join(", ", allowedCcRoles));
                        }
                        ccEmployees.add(ccEmployee);
                }

                // Create leave request entity
                LeaveRequest leaveRequest = leaveRequestMapper.toEntity(dto);
                leaveRequest.setLeaveType(leaveType);
                leaveRequest.setEmployee(employee);
                leaveRequest.setToEmail(toEmailEmployee);
                leaveRequest.setStatus(LeaveStatus.PENDING);
                leaveRequest.setIsDeleted(false);

                // Calculate leave duration
                Integer duration = calculateLeaveDuration(dto.getStartDate(), dto.getEndDate(), dto.getHalfDay(),
                                employee.getCompany());
                leaveRequest.setLeaveDuration(duration);

                // Save leave request
                LeaveRequest savedLeaveRequest = leaveRequestRepository.save(leaveRequest);

                // Create CC email entries
                List<LeaveRequestCc> ccList = ccEmployees.stream()
                                .map(ccEmployee -> {
                                        LeaveRequestCc cc = new LeaveRequestCc();
                                        cc.setLeaveRequest(savedLeaveRequest);
                                        cc.setEmployee(ccEmployee);
                                        return cc;
                                })
                                .collect(Collectors.toList());

                leaveRequestCcRepository.saveAll(ccList);
                savedLeaveRequest.setCcEmails(ccList);

                // Send email notifications
                sendLeaveRequestEmail(savedLeaveRequest, toEmailEmployee, ccEmployees);

                return leaveRequestMapper.toResponseDto(savedLeaveRequest);
        }

        @Override
        @Transactional
        public LeaveRequestResponseDto updateLeaveRequest(Long id, LeaveRequestDto dto, String userEmail) {

                // Fetch existing leave request
                LeaveRequest existingRequest = leaveRequestRepository.findByIdAndIsDeletedFalse(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                ValidationMessage.LEAVE_REQUEST_NOT_FOUND));

                // Get authenticated employee
                Employee authenticatedEmployee = employeeRepository.findByEmail(userEmail)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                ValidationMessage.EMPLOYEE_ID_NOT_FOUND));

                // Authorization — only owner can edit
                if (!existingRequest.getEmployee().getId().equals(authenticatedEmployee.getId())) {
                        throw new InvalidParameterException(ValidationMessage.UNAUTHORIZED_LEAVE_EDIT);
                }

                // Only PENDING requests can be edited
                if (existingRequest.getStatus() != LeaveStatus.PENDING) {
                        throw new InvalidParameterException(
                                        ValidationMessage.PENDING_ONLY_EDIT + existingRequest.getStatus());
                }

                // Validate date range
                if (dto.getStartDate().isAfter(dto.getEndDate())) {
                        throw new InvalidParameterException(ValidationMessage.INVALID_DATE_RANGE);
                }

                // Validate half-day
                if (dto.getHalfDay() && dto.getHalfDayType() == null) {
                        throw new InvalidParameterException(ValidationMessage.HALF_DAY_TYPE_REQUIRED);
                }

                // Validate leave type
                LeaveType leaveType = leaveTypeRepository.findById(dto.getLeaveTypeId())
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                ValidationMessage.LEAVE_TYPE_NOT_FOUND));

                // ------- Update main request fields -------
                existingRequest.setLeaveType(leaveType);
                existingRequest.setStartDate(dto.getStartDate());
                existingRequest.setEndDate(dto.getEndDate());
                existingRequest.setReason(dto.getReason());
                existingRequest.setHalfDay(dto.getHalfDay());
                existingRequest.setHalfDayType(dto.getHalfDayType());
                // ToEmail and CcEmails are NOT updated (preserved from existingRequest)

                // Recalculate duration
                Integer duration = calculateLeaveDuration(
                                dto.getStartDate(),
                                dto.getEndDate(),
                                dto.getHalfDay(),
                                authenticatedEmployee.getCompany());

                // Save main entity first
                LeaveRequest updated = leaveRequestRepository.save(existingRequest);

                // ------- Send notification email -------
                // Use existing recipients
                List<Employee> currentCcEmployees = existingRequest.getCcEmails().stream()
                                .map(LeaveRequestCc::getEmployee)
                                .collect(Collectors.toList());

                sendLeaveRequestEmail(updated, existingRequest.getToEmail(), currentCcEmployees);

                return leaveRequestMapper.toResponseDto(updated);
        }

        private boolean hasRole(Employee employee, String roleName) {
                if (employee.getRole() == null) {
                        return false;
                }
                return employee.getRole().stream()
                                .anyMatch(role -> roleName.equals(role.getName()));
        }

        private Integer calculateLeaveDuration(LocalDate startDate, LocalDate endDate, Boolean halfDay,
                        Company company) {
                // Fetch holidays and weekly offs for the company
                List<Holiday> holidays = holidayRepository.findByCompanyId(company.getId());
                List<CompanyWeeklyOff> weeklyOffs = companyWeeklyOffRepository.findByCompanyId(company.getId());

                int workingDays = 0;
                LocalDate currentDate = startDate;

                // Calculate total working days excluding holidays and weekends
                while (!currentDate.isAfter(endDate)) {
                        final LocalDate dateToCheck = currentDate;
                        boolean isHoliday = holidays.stream().anyMatch(h -> h.getDate().equals(dateToCheck));

                        boolean isWeeklyOff = weeklyOffs.stream()
                                        .filter(CompanyWeeklyOff::getIsActive)
                                        .anyMatch(off -> {
                                                boolean sameDay = off.getDayOfWeek() == dateToCheck.getDayOfWeek();
                                                boolean yearMatch = off.getYear() == null
                                                                || off.getYear().equals(dateToCheck.getYear());
                                                return sameDay && yearMatch;
                                        });

                        if (!isHoliday && !isWeeklyOff) {
                                workingDays++;
                        }
                        currentDate = currentDate.plusDays(1);
                }

                // If half-day is selected, each working day counts as 0.5 days
                // So divide the total working days by 2
                // Example: 4 working days with half-day = 4 / 2 = 2 days leave duration
                if (halfDay && workingDays > 0) {
                        return workingDays / 2;
                }

                return workingDays;
        }

        private void sendLeaveRequestEmail(LeaveRequest leaveRequest, Employee toEmployee, List<Employee> ccEmployees) {
                try {
                        // Check if mail sender is configured
                        if (mailSender == null) {
                                System.out.println(
                                                "Email sending is disabled - JavaMailSender is not configured. To enable email notifications, configure spring.mail properties in application.properties");
                                return;
                        }

                        // Get email configuration
                        List<Email> emailConfigs = emailRepository.findAll();
                        if (emailConfigs.isEmpty()) {
                                System.out.println("Email configuration not found in database");
                                return;
                        }

                        Email emailConfig = emailConfigs.get(0);

                        // Prepare email recipients
                        List<String> recipients = new ArrayList<>();
                        recipients.add(toEmployee.getEmail());
                        ccEmployees.forEach(emp -> recipients.add(emp.getEmail()));

                        // Create email message
                        SimpleMailMessage message = new SimpleMailMessage();
                        message.setFrom(emailConfig.getSentEmail());
                        message.setTo(toEmployee.getEmail());

                        if (!ccEmployees.isEmpty()) {
                                String[] ccEmails = ccEmployees.stream()
                                                .map(Employee::getEmail)
                                                .toArray(String[]::new);
                                message.setCc(ccEmails);
                        }

                        message.setSubject("New Leave Request - " + leaveRequest.getEmployee().getFirstName() + " " +
                                        leaveRequest.getEmployee().getLastName());

                        String emailBody = buildEmailBody(leaveRequest);
                        message.setText(emailBody);

                        // Send email
                        mailSender.send(message);
                        System.out.println("Leave request email sent successfully to: " + toEmployee.getEmail());

                } catch (Exception e) {
                        // Log error but don't fail the request creation
                        System.err.println("Failed to send email: " + e.getMessage());
                        e.printStackTrace();
                }
        }

        private String buildEmailBody(LeaveRequest leaveRequest) {
                StringBuilder body = new StringBuilder();
                body.append("Dear HR,\n\n");
                body.append("A new leave request has been submitted:\n\n");
                body.append("Employee: ").append(leaveRequest.getEmployee().getFirstName())
                                .append(" ").append(leaveRequest.getEmployee().getLastName()).append("\n");
                body.append("Email: ").append(leaveRequest.getEmployee().getEmail()).append("\n");
                body.append("Leave Type: ").append(leaveRequest.getLeaveType().getLeaveType()).append("\n");
                body.append("Start Date: ").append(leaveRequest.getStartDate()).append("\n");
                body.append("End Date: ").append(leaveRequest.getEndDate()).append("\n");
                body.append("Duration: ").append(leaveRequest.getLeaveDuration()).append(" day(s)\n");

                if (leaveRequest.getHalfDay()) {
                        body.append("Half Day: Yes (").append(leaveRequest.getHalfDayType()).append(")\n");
                }

                body.append("Reason: ").append(leaveRequest.getReason()).append("\n\n");
                body.append("Please review and take appropriate action.\n\n");
                body.append("Best regards,\n");
                body.append("LMS System");

                return body.toString();
        }

        // Paginated
        @Override
        public Page<LeaveRequestResponseDto> getAllLeaveRequests(Pageable pageable) {
                Page<LeaveRequest> leaveRequests = leaveRequestRepository.findByIsDeletedFalse(pageable);
                return leaveRequests.map(leaveRequestMapper::toResponseDto);
        }

        // Non-paginated
        @Override
        public List<LeaveRequestResponseDto> getAllLeaveRequests() {
                List<LeaveRequest> leaveRequests = leaveRequestRepository.findByIsDeletedFalse();
                return leaveRequests.stream()
                                .map(leaveRequestMapper::toResponseDto)
                                .collect(Collectors.toList());
        }

        @Override
        public LeaveRequestResponseDto getLeaveRequestById(Long id) {

                LeaveRequest leaveRequest = leaveRequestRepository.findByIdAndIsDeletedFalse(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                ValidationMessage.LEAVE_REQUEST_NOT_FOUND));

                return leaveRequestMapper.toResponseDto(leaveRequest);
        }

        @Override
        @Transactional
        public void deleteLeaveRequest(Long leaveRequestId, String userEmail) {

                LeaveRequest leaveRequest = leaveRequestRepository.findByIdAndIsDeletedFalse(leaveRequestId)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                ValidationMessage.LEAVE_REQUEST_NOT_FOUND));

                // Optional ownership check
                // if (!leaveRequest.getEmployee().getEmail().equals(userEmail)) {
                // throw new AccessDeniedException("You are not allowed to delete this leave
                // request");
                // }

                leaveRequest.setIsDeleted(true);
                leaveRequestRepository.save(leaveRequest);
        }

        @Override
        public List<LeaveRequestResponseDto.EmployeeInfo> getCcEmails(String userEmail) {
                // 1. Fetch employee from authenticated user's email
                Employee employee = employeeRepository.findByEmail(userEmail)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                ValidationMessage.EMPLOYEE_ID_NOT_FOUND));

                // 2. Lookup notification configuration for the employee's company
                LeaveNotificationConfig config = notificationConfigRepository
                                .findByCompanyIdAndIsActiveTrue(employee.getCompany().getId())
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                ValidationMessage.NOTIFICATION_CONFIG_NOT_CONFIGURED));

                // 3. Get the list of logged-in user's role IDs
                List<Long> userRoleIds = employee.getRole().stream()
                                .map(Role::getId)
                                .collect(Collectors.toList());

                // 4. Filter config for CC roles based on user's roles
                List<Long> ccRoleIds = config.getCcRoles().stream()
                                .filter(ccConfig -> userRoleIds.contains(ccConfig.getForRole().getId()))
                                .map(ccConfig -> ccConfig.getCcRole().getId())
                                .collect(Collectors.toList());

                if (ccRoleIds.isEmpty()) {
                        return new ArrayList<>();
                }

                // 5. Fetch employees with the determined CC roles in the same company
                List<Employee> ccEmployees = employeeRepository.findDistinctByCompanyIdAndRoleIdIn(
                                employee.getCompany().getId(), ccRoleIds);

                // 6. Convert to EmployeeInfo and return
                return ccEmployees.stream()
                                .map(emp -> new LeaveRequestResponseDto.EmployeeInfo(
                                                emp.getId(),
                                                emp.getFirstName(),
                                                emp.getLastName(),
                                                emp.getEmail()))
                                .collect(Collectors.toList());
        }

}