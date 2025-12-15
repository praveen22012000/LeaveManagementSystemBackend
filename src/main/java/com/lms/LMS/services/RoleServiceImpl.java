package com.lms.LMS.services;

import com.lms.LMS.entities.Role;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.RoleMapper;
import com.lms.LMS.repositories.RoleRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public void deleteRole(Long id) {

        if (id <= 0) {
            throw new InvalidParameterException(
                    ValidationMessage.DEPARTMENT_ID_INVALID
            );
        }

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.ROLE_NOT_FOUND));

        // Remove role from employees first (VERY IMPORTANT)
        if (role.getEmployee() != null) {
            role.getEmployee().forEach(employee ->
                    employee.getRole().remove(role));
        }

        roleRepository.delete(role);
    }
}


