package com.lms.LMS.exceptionHandlers;

import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.utils.ErrorCodes;
import com.lms.LMS.utils.ErrorDetails;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import org.springframework.web.server.MethodNotAllowedException;
import org.springframework.web.servlet.resource.NoResourceFoundException;


import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @Autowired
    private ErrorCodes errorCodes;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ErrorDetails>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        List<ErrorDetails> errors = new ArrayList<>();

        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = error instanceof org.springframework.validation.FieldError
                    ? ((org.springframework.validation.FieldError) error).getField()
                    : "Unknown Field";

            String message = error.getDefaultMessage();
            errors.add(new ErrorDetails(
                    new Date(),
                    "Invalid value for " + fieldName + ": " + message,
                    errorCodes.getInputNotValid()
            ));
        });

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }





    // -------------------- Data Integrity (Foreign key Issue)--------------------
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ResponseWrapper<?>> handleDataIntegrityViolationExceptions(DataIntegrityViolationException ex) {

        if (ex.getMessage().contains("foreign key constraint fails")) {
            return ResponseEntity.badRequest().body(
                    new ResponseWrapper<>(RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                            ValidationMessage.FOREIGN_KEY_CONSTRAINT,
                            null)
            );
        }

        int start = ex.getMessage().indexOf("[") + 1;
        int end = ex.getMessage().indexOf("]", start);
        String extracted = (start > 0 && end > start) ? ex.getMessage().substring(start, end) : "Unknown Error";

        return ResponseEntity.badRequest().body(
                new ResponseWrapper<>(RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        extracted,
                        ex.getMessage())
        );
    }

    // -------------------- NotFound --------------------
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ResponseWrapper<?>> handleNoSuchElement(NoSuchElementException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getNotFound()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.NOT_FOUND.getCode(),
                        ValidationMessage.NOT_FOUND,
                        Collections.singletonList(detail)
                ));
    }

    //--------------------------AlreadyExit----------------------------------------------------
    @ExceptionHandler(AlreadyExistsException.class)
    public ResponseEntity<ResponseWrapper<?>> handleAlreadyExistsException(AlreadyExistsException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getAlreadyExists()
        );

        return ResponseEntity
                .badRequest()
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.ALREADY_EXISTS.getCode(),
                        ValidationMessage.ALREADY_EXIST,
                        Collections.singletonList(detail)
                ));
    }

    //-----------------------------invalidParameter---------------------------------------
    @ExceptionHandler(InvalidParameterException.class)
    public ResponseEntity<ResponseWrapper<?>> handleInvalidParameterException(InvalidParameterException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getInvalidParameter()
        );

        return ResponseEntity
                .badRequest()
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ValidationMessage.INVALID_PARAMETER,
                        Collections.singletonList(detail)
                ));
    }

    //----------------------------------------MissingFieldException--------------------------------
    @ExceptionHandler(MissingFieldException.class)
    public ResponseEntity<ResponseWrapper<?>> handleMissingFieldException(MissingFieldException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getMissingField()
        );

        return ResponseEntity
                .badRequest()
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ValidationMessage.MISMATCH_FIELD,
                        Collections.singletonList(detail)
                ));
    }


    //-----------------------------------InvalidFieldException---------------------------------------
    @ExceptionHandler(InvalidFieldException.class)
    public ResponseEntity<ResponseWrapper<?>> handleInvalidFieldException(InvalidFieldException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getInvalidField()
        );

        return ResponseEntity
                .badRequest()
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ValidationMessage.INVALID_INPUT,
                        Collections.singletonList(detail)
                ));
    }

    //----------------------------------MissingParameterException--------------------------------------------------
    @ExceptionHandler(MissingParameterException.class)
    public ResponseEntity<ResponseWrapper<?>> handleMissingParameterException(MissingParameterException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getMissingParameter()
        );

        return ResponseEntity
                .badRequest()
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ValidationMessage.MISSING_PARAMETER,
                        Collections.singletonList(detail)
                ));
    }

    ///-------------------------------InvalidEndpointException----------------------------------
    @ExceptionHandler(InvalidEndpointException.class)
    public ResponseEntity<ResponseWrapper<?>> handleInvalidEndpoint(InvalidEndpointException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getInvalidEndpoint()
        );

        return ResponseEntity.badRequest().body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ValidationMessage.INVALID_URL,
                        Collections.singletonList(detail)
                )
        );
    }

//    ///-------------------------------InvalidEndpointException----------------------------------
//    @ExceptionHandler(InvalidEndpointException.class)
//    public ResponseEntity<ResponseWrapper<?>> handleInvalidEndpoint(InvalidEndpointException ex) {
//
//        ErrorDetails detail = new ErrorDetails(
//                new Date(),
//                ex.getMessage(),
//                errorCodes.getInvalidEndpoint()
//        );
//
//        return ResponseEntity.badRequest().body(
//                new ResponseWrapper<>(
//                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
//                        ValidationMessage.INVALID_URL,
//                        Collections.singletonList(detail)
//                )
//        );
//    }

    //----------------------------------------HttpRequestMethodNotSupportedException--------------------------------
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ResponseWrapper<?>> handleInvalidHttpMethod(HttpRequestMethodNotSupportedException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getInvalidHttpMethod()
        );

        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.METHOD_NOT_ALLOWED.getCode(),
                        ValidationMessage.WRONG_API_METHOD,
                        Collections.singletonList(detail)
                ));
    }

    //---------------------------------UnauthorizedException----------------------------------
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ResponseWrapper<?>> handleUnauthorized(UnauthorizedException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getUnauthorized()
        );

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.UNAUTHORIZED.getCode(),
                        ValidationMessage.UNAUTHORIZED,
                        Collections.singletonList(detail)
                )
        );
    }

    //----------------------------TokenExpiredException----------------------------------------
    @ExceptionHandler(TokenExpiredException.class)
    public ResponseEntity<ResponseWrapper<?>> handleTokenExpired(TokenExpiredException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getTokenExpired()
        );

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.UNAUTHORIZED.getCode(),
                        ValidationMessage.TOKEN_EXPIRED,
                        Collections.singletonList(detail)
                )
        );
    }

    //--------------------------------------TokenInvalidException---------------------------------
    @ExceptionHandler(TokenInvalidException.class)
    public ResponseEntity<ResponseWrapper<?>> handleTokenInvalid(TokenInvalidException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getTokenInvalid()
        );

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.UNAUTHORIZED.getCode(),
                        ValidationMessage.TOKEN_INVALID,
                        Collections.singletonList(detail)
                )
        );
    }

    //---------------------------------------TokenMissingException-------------------------------
    @ExceptionHandler(TokenMissingException.class)
    public ResponseEntity<ResponseWrapper<?>> handleTokenMissing(TokenMissingException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getTokenMissing()
        );

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.UNAUTHORIZED.getCode(),
                        ValidationMessage.TOKEN_MISSING,
                        Collections.singletonList(detail)
                )
        );
    }

    // HTTP Related Exceptions
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ResponseWrapper<?>> handleUnreadablePayload(HttpMessageNotReadableException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getInvalidField()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.INVALID_PAYLOAD.getCode(),
                        ValidationMessage.WRONG_JSON,
                        Collections.singletonList(detail)
                ));
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ResponseWrapper<?>> handleArgumentMismatch(MethodArgumentTypeMismatchException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getInvalidEndpoint()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ValidationMessage.INVALID_URL,
                        Collections.singletonList(detail)
                )
        );
    }

    // Catch-All Fallback Exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseWrapper<?>> handleGeneralException(Exception ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getInternalServerError()
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.INTERNAL_SERVER_ERROR.getCode(),
                        ValidationMessage.INTERNAL_SERVER_ERROR,
                        Collections.singletonList(detail)
                ));
    }

    // -------------------- Bad Credentials --------------------
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ResponseWrapper<?>> handleBadCredentialsException(BadCredentialsException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getUnauthorized()
        );

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.INVALID_CREDENTIALS.getCode(),
                        ValidationMessage.INVALID_CREDENTIAL,
                        Collections.singletonList(detail)
                ));
    }

    // -------------------- Invalid Path --------------------
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ResponseWrapper<?>> handleInvalidPath(NoResourceFoundException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getWrongPath());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.NOT_FOUND.getCode(),
                        ValidationMessage.WRONG_ENDPOINT,
                        Collections.singletonList(detail)
                )
        );
    }


    // -------------------- Custom Bad Request --------------------
    @ExceptionHandler(CustomBadRequestException.class)
    public ResponseEntity<ResponseWrapper<?>> handleCustomBadRequest(CustomBadRequestException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),
                errorCodes.getInvalidInput()
        );

        return ResponseEntity
                .badRequest()
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ValidationMessage.INVALID_INPUT,
                        Collections.singletonList(detail)
                ));
    }

    // -------------------- NOT FOUND --------------------
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ResponseWrapper<?>> handleResourceNotFound(ResourceNotFoundException ex) {
        ErrorDetails d = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getNotFound());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseWrapper<>(
                RestApiResponseStatusCode.NOT_FOUND.getCode(),
                RestApiResponseStatusCode.NOT_FOUND.getMessage(),
                Collections.singletonList(d)
        ));
    }


    @ExceptionHandler(TokenAlreadyRevokedException.class)
    public ResponseEntity<ResponseWrapper<List<ErrorDetails>>> handleTokenAlreadyRevoked(TokenAlreadyRevokedException ex) {
        ErrorDetails detail = new ErrorDetails(
                new Date(),
                "Token Already Revoked",
                errorCodes.getAccessRevoked() // assume you have this error code; if not → create it
        );

        ResponseWrapper<List<ErrorDetails>> wrapper = new ResponseWrapper<>(
                RestApiResponseStatusCode.BAD_REQUEST.getCode(), // 4000
                ValidationMessage.ACCESS_REVOKED,
                Collections.singletonList(detail)
        );

        return ResponseEntity.badRequest().body(wrapper);
    }



}