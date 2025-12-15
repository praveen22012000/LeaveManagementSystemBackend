package com.lms.LMS.controller;

import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.RoleService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointBundle.ROLE)
public class RoleController {
    private final RoleService roleService;

    @DeleteMapping
    public ResponseEntity<ResponseWrapper<Object>> deleteDepartmentWithoutId() {
        throw new MissingParameterException(ValidationMessage.MISSING_PARAMETER);
    }

    @DeleteMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<Void>> deleteRole(@PathVariable Long id) {

        roleService.deleteRole(id);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.SUCCESSFUL,
                        null
                )
        );
    }
}
