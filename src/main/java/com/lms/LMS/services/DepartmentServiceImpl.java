package com.lms.LMS.services;

import com.lms.LMS.dto.request.DepartmentRequestDto;
import com.lms.LMS.dto.response.DepartmentResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Department;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.AlreadyExistsException;
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.DepartmentMapper;
import com.lms.LMS.repositories.CompanyRepository;
import com.lms.LMS.repositories.DepartmentRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService{
    private final DepartmentRepository departmentRepository;
    private final CompanyRepository companyRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public DepartmentResponseDto updateDepartment(Long departmentId, DepartmentRequestDto departmentRequestDto) {
        if (departmentRequestDto.getName() == null || departmentRequestDto.getName().isBlank()) {
            throw new IllegalArgumentException(ValidationMessage.NAME_CANNOT_BE_EMPTY);
        }

        if (departmentRequestDto.getCompany_id() == null) {
            throw new IllegalArgumentException(ValidationMessage.COMPANY_ID_REQUIRED);
        }

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.DEPARTMENT_NOT_FOUND));

        Company company = companyRepository.findById(departmentRequestDto.getCompany_id())
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.COMPANY_NOT_FOUND));

        boolean alreadyExists = departmentRepository.existsByNameAndCompany_IdAndIdNot(
                        departmentRequestDto.getName(),
                        departmentRequestDto.getCompany_id(),
                        departmentId
                );

        if (alreadyExists) {
            throw new AlreadyExistsException(ValidationMessage.DEPARTMENT_EXISTS);
        }

        department.setName(departmentRequestDto.getName());
        department.setCompany(company);
        Department updatedDepartment = departmentRepository.save(department);
        return departmentMapper.toDto(updatedDepartment);
    }
    @Override
    public Page<DepartmentResponseDto> getDepartmentsByCompanyId(Long companyId, int page, int size)
    {
        if(companyId==null)
        {
            throw new MissingParameterException("companyId can not be null");
        }

        if(size<=0 && page <0 )
        {
            throw new InvalidPageSizeException("Invalid values for the page and size");
        }

        if(size<=0)
        {
            throw new InvalidPageSizeException("Invalid value for the size");
        }

        if(page<0)
        {
            throw new InvalidPageSizeException("Invalid value for the page");
        }

        if(!companyRepository.existsById(companyId))
        {
            throw new ResourceNotFoundException("Company does not exist in ID"+companyId);
        }

        PageRequest pageable= PageRequest.of(page,size);

        Page<Department> departmentPage=departmentRepository.findByCompanyId(companyId,pageable);


//  CASE 1: Company has NO departments
        if (departmentPage.getTotalElements() == 0) {
            throw new ResourceNotFoundException(
                    "No departments exist for this company"
            );
        }

        if (page >= departmentPage.getTotalPages()) {
            throw new ResourceNotFoundException(
                    "page is not found"
            );
        }

        return departmentPage.map(departmentMapper::toDto);

    }
    @Override
    public DepartmentResponseDto departmentGetById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.DEPARTMENT_NOT_FOUND));

        return departmentMapper.toDto(department);
    }
    @Override
    public void deleteDepartment(Long id){
        if (id <= 0) {
            throw new InvalidParameterException(
                    ValidationMessage.DEPARTMENT_ID_INVALID
            );
        }

        Department department= departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.DEPARTMENT_NOT_FOUND+ id));
        departmentRepository.delete(department);
    }
}
