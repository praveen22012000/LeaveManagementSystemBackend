package com.lms.LMS.utils;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Data
@Component
@PropertySource("classpath:ErrorMessages.properties")
public class ErrorCodes {

    @Value("${validation.notFound}")
    private String notFound;

    @Value("${validation.alreadyExists}")
    private String alreadyExists;

    @Value("${validation.invalidParameter}")
    private String invalidParameter;

    @Value("${validation.missingField}")
    private String missingField;

    @Value("${validation.invalidField}")
    private String invalidField;

    @Value("${validation.missingParameter}")
    private String missingParameter;

    @Value("${validation.invalidEndpoint}")
    private String invalidEndpoint;

    @Value("${validation.invalidHttpMethod}")
    private String invalidHttpMethod;

    @Value("${validation.unauthorized}")
    private String unauthorized;

    @Value("${validation.tokenExpired}")
    private String tokenExpired;

    @Value("${validation.tokenInvalid}")
    private String tokenInvalid;

    @Value("${validation.tokenMissing}")
    private String tokenMissing;

    @Value("${validation.entry.notValid}")
    private String inputNotValid;

    @Value("${validation.wrongPath}")
    private String wrongPath;

    @Value("${validation.internalServerError}")
    private String internalServerError;

    @Value("${validation.entryNotValid}")
    private String entryNotValid;

    @Value("${validation.wrongPath}")
    private String wrongPath;

    @Value("${validation.internalServerError}")
    private String internalServerError;

    @Value("${validation.accessRevoked}")
    private String accessRevoked;


    @Value("${validation.invalidInput}")
    private String invalidInput;
}
