package com.lms.LMS.services;

import com.lms.LMS.dto.request.CarryForwardRequestDto;
import com.lms.LMS.dto.response.LeaveBalanceResponseDto;
import com.lms.LMS.dto.response.LeaveTypeBalanceDto;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.entities.EmployeeLeaveAllocation;
import com.lms.LMS.entities.LeavePolicy;
import com.lms.LMS.entities.LeaveType;
import com.lms.LMS.repositories.EmployeeLeaveAllocationRepository;
import com.lms.LMS.repositories.EmployeeRepository;
import com.lms.LMS.repositories.LeavePolicyRepository;
import com.lms.LMS.repositories.LeaveTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LeaveAllocationServiceImpl implements LeaveAllocationService {

    private final EmployeeRepository employeeRepository;
    private final LeavePolicyRepository leavePolicyRepository;
    private final LeaveTypeRepository leaveTypeRepository;
    private final EmployeeLeaveAllocationRepository allocationRepository;

    @Override
    @Transactional
    public void allocateLeavesForYear(Integer year) {
        int allocationYear = (year != null) ? year : LocalDate.now().getYear();
        List<Employee> employees = employeeRepository.findAll();
        List<LeaveType> leaveTypes = leaveTypeRepository.findAll();
        List<LeavePolicy> policies = leavePolicyRepository.findAll();

        System.out.println("Starting Allocation for Year: " + allocationYear);
        System.out.println("Found Employees: " + employees.size());
        System.out.println("Found LeaveTypes: " + leaveTypes.size());
        System.out.println("Found Policies: " + policies.size());

        for (Employee employee : employees) {
            // Calculate total experience
            int previousExperience = employee.getPreviousExperience() != null ? employee.getPreviousExperience() : 0;
            Period period = Period.between(employee.getJoinDate(), LocalDate.now());
            int experienceInOrg = period.getYears();
            int totalExperience = previousExperience + experienceInOrg;

            System.out.println("Employee ID: " + employee.getId() + ", Total Exp: " + totalExperience + " (Prev: "
                    + previousExperience + ", Org: " + experienceInOrg + ")");

            for (LeaveType leaveType : leaveTypes) {
                // Find matching policy
                Optional<LeavePolicy> matchingPolicy = policies.stream()
                        .filter(p -> p.getLeaveType().getId() == leaveType.getId() && !p.getIsDeleted())
                        .filter(p -> totalExperience >= p.getMinExperience() && totalExperience <= p.getMaxExperience())
                        .findFirst();

                if (matchingPolicy.isPresent()) {
                    System.out.println("  Matched Policy for LeaveType " + leaveType.getId() + ": "
                            + matchingPolicy.get().getDaysAllowed() + " days");
                    LeavePolicy policy = matchingPolicy.get();

                    // Check if allocation already exists
                    Optional<EmployeeLeaveAllocation> existingAllocation = allocationRepository
                            .findByEmployeeIdAndLeaveTypeIdAndYear(employee.getId(), leaveType.getId(), allocationYear);

                    EmployeeLeaveAllocation allocation;
                    if (existingAllocation.isPresent()) {
                        allocation = existingAllocation.get();
                        // Update allocated days if policy changed (optional logic, but good for
                        // re-runs)
                        allocation.setAllocatedDays(policy.getDaysAllowed());
                        allocation.setPolicy(policy);
                    } else {
                        allocation = new EmployeeLeaveAllocation();
                        allocation.setEmployee(employee);
                        allocation.setLeaveType(leaveType);
                        allocation.setPolicy(policy);
                        allocation.setAllocatedDays(policy.getDaysAllowed());
                        allocation.setCarriedForwardDays(0); // Default to 0, will be updated by carry forward process
                        allocation.setYear(allocationYear);
                        allocation.setUsedDays(0);
                    }
                    allocationRepository.save(allocation);
                } else {
                    System.out.println(
                            "  NO Policy found for LeaveType " + leaveType.getId() + " and Exp " + totalExperience);
                }
            }
        }
    }

    @Override
    @Transactional
    public void processCarryForward(CarryForwardRequestDto dto) {
        int fromYear = dto.getFromYear();
        int toYear = dto.getToYear();

        System.out.println("Processing Carry Forward from " + fromYear + " to " + toYear);

        List<EmployeeLeaveAllocation> previousAllocations = allocationRepository.findByYear(fromYear);

        for (EmployeeLeaveAllocation prevAlloc : previousAllocations) {
            // Check if policy allows carry forward
            LeavePolicy policy = prevAlloc.getPolicy();
            if (Boolean.TRUE.equals(policy.getCarryForwardAllowed())) {
                int remainingDays = prevAlloc.getAllocatedDays() + prevAlloc.getCarriedForwardDays()
                        - prevAlloc.getUsedDays();

                if (remainingDays > 0) {
                    int maxCarryForward = policy.getMaxCarryForwardDays() != null ? policy.getMaxCarryForwardDays() : 0;
                    int carryForwardDays = Math.min(remainingDays, maxCarryForward);

                    if (carryForwardDays > 0) {
                        // Find or create allocation for next year
                        EmployeeLeaveAllocation currentAlloc = allocationRepository
                                .findByEmployeeIdAndLeaveTypeIdAndYear(prevAlloc.getEmployee().getId(),
                                        prevAlloc.getLeaveType().getId(), toYear)
                                .orElseGet(() -> {
                                    EmployeeLeaveAllocation newAlloc = new EmployeeLeaveAllocation();
                                    newAlloc.setEmployee(prevAlloc.getEmployee());
                                    newAlloc.setLeaveType(prevAlloc.getLeaveType());
                                    newAlloc.setPolicy(policy); // Use same policy or should fetch new? Using same for
                                    // now
                                    newAlloc.setAllocatedDays(policy.getDaysAllowed()); // Base allocation
                                    newAlloc.setYear(toYear);
                                    newAlloc.setUsedDays(0);
                                    return newAlloc;
                                });

                        currentAlloc.setCarriedForwardDays(carryForwardDays);
                        allocationRepository.save(currentAlloc);
                        System.out.println("Carried forward " + carryForwardDays + " days for Employee "
                                + prevAlloc.getEmployee().getId() + ", Type "
                                + prevAlloc.getLeaveType().getLeaveType());
                    }
                }
            }
        }
    }

    @Override
    public LeaveBalanceResponseDto getEmployeeLeaveBalance(Long employeeId, Integer year) {
        int targetYear = (year != null) ? year : LocalDate.now().getYear();
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        List<EmployeeLeaveAllocation> allocations = allocationRepository.findByEmployeeIdAndYear(employeeId,
                targetYear);

        List<LeaveTypeBalanceDto> balances = allocations.stream().map(alloc -> {
            LeaveTypeBalanceDto dto = new LeaveTypeBalanceDto();
            dto.setLeaveTypeId(alloc.getLeaveType().getId());
            dto.setLeaveTypeName(alloc.getLeaveType().getLeaveType());
            dto.setAllocatedDays(alloc.getAllocatedDays());
            dto.setCarriedForwardDays(alloc.getCarriedForwardDays());
            dto.setUsedDays(alloc.getUsedDays());
            dto.setRemainingDays(alloc.getAllocatedDays() + alloc.getCarriedForwardDays() - alloc.getUsedDays());
            return dto;
        }).collect(Collectors.toList());

        return new LeaveBalanceResponseDto(employeeId, employee.getFirstName() + " " + employee.getLastName(),
                targetYear, balances);
    }

    @Override
    public List<LeaveBalanceResponseDto> getAllAllocations(Integer year) {
        int targetYear = (year != null) ? year : LocalDate.now().getYear();
        List<EmployeeLeaveAllocation> allocations = allocationRepository.findByYear(targetYear);

        // Group by Employee
        java.util.Map<Employee, List<EmployeeLeaveAllocation>> groupedByEmployee = allocations.stream()
                .collect(Collectors.groupingBy(EmployeeLeaveAllocation::getEmployee));

        return groupedByEmployee.entrySet().stream().map(entry -> {
            Employee employee = entry.getKey();
            List<EmployeeLeaveAllocation> empAllocations = entry.getValue();

            List<LeaveTypeBalanceDto> balances = empAllocations.stream().map(alloc -> {
                LeaveTypeBalanceDto dto = new LeaveTypeBalanceDto();
                dto.setLeaveTypeId(alloc.getLeaveType().getId());
                dto.setLeaveTypeName(alloc.getLeaveType().getLeaveType());
                dto.setAllocatedDays(alloc.getAllocatedDays());
                dto.setCarriedForwardDays(alloc.getCarriedForwardDays());
                dto.setUsedDays(alloc.getUsedDays());
                dto.setRemainingDays(alloc.getAllocatedDays() + alloc.getCarriedForwardDays() - alloc.getUsedDays());
                return dto;
            }).collect(Collectors.toList());

            return new LeaveBalanceResponseDto(employee.getId(), employee.getFirstName() + " " + employee.getLastName(),
                    targetYear, balances);
        }).collect(Collectors.toList());
    }
}
