package com.lms.LMS.controller;

import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.DesignationService;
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
@RequestMapping(EndpointBundle.DESIGNATION)
@RequiredArgsConstructor
public class DesignationController {

    @Autowired
    private  DesignationService designationService;

    @DeleteMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<Object>> deleteDesignation(@PathVariable Long id) {
        designationService.deleteDesignation(id);
        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.DELETED.getCode(),
                        ValidationMessage.DELETE_SUCCESS,
                        null
                )
        );
    }
}
