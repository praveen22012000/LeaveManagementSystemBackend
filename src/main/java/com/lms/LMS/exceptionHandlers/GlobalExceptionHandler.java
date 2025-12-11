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
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @Autowired
    private ErrorCodes errorCodes;

    // -------------------- Validation Errors --------------------
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseWrapper<?>> handleValidationExceptions(MethodArgumentNotValidException ex) {

        List<ErrorDetails> details = new ArrayList<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            details.add(new ErrorDetails(
                    new Date(),
                    error.getDefaultMessage(),
                    errorCodes.getInputNotValid()
            ));
        });

        String mainMessage = ex.getBindingResult().getFieldErrors().isEmpty()
                ? "Validation failed"
                : ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        mainMessage,
                        details
                ));
    }

    // -------------------- Data Integrity --------------------
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ResponseWrapper<?>> handleDataIntegrityViolationExceptions(DataIntegrityViolationException ex) {

        String message = ex.getMessage() == null ? "Data integrity violation" : ex.getMessage();

        if (message.contains("foreign key")) {
            return ResponseEntity.badRequest().body(
                    new ResponseWrapper<>(
                            RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                            ValidationMessage.FOREIGN_KEY_CONSTRAINT,
                            null
                    )
            );
        }

        return ResponseEntity.badRequest().body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        message,
                        null
                )
        );
    }

    // -------------------- Not Found --------------------
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ResponseWrapper<?>> handleResourceNotFound(ResourceNotFoundException ex) {
        ErrorDetails d = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getNotFound());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.NOT_FOUND.getCode(),
                        RestApiResponseStatusCode.NOT_FOUND.getMessage(),
                        Collections.singletonList(d)
                )
        );
    }

    // -------------------- Already Exists --------------------
    @ExceptionHandler(AlreadyExistsException.class)
    public ResponseEntity<ResponseWrapper<?>> handleAlreadyExistsException(AlreadyExistsException ex) {

        ErrorDetails detail = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getAlreadyExists());

        return ResponseEntity.badRequest().body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.ALREADY_EXISTS.getCode(),
                        ValidationMessage.ALREADY_EXIST,
                        Collections.singletonList(detail)
                ));
    }

    // -------------------- Invalid Parameter --------------------
    @ExceptionHandler(InvalidParameterException.class)
    public ResponseEntity<ResponseWrapper<?>> handleInvalidParameterException(InvalidParameterException ex) {

        ErrorDetails detail = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getInvalidParameter());

        return ResponseEntity.badRequest().body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ValidationMessage.INVALID_PARAMETER,
                        Collections.singletonList(detail)
                ));
    }

    // -------------------- Missing Field --------------------
    @ExceptionHandler(MissingFieldException.class)
    public ResponseEntity<ResponseWrapper<?>> handleMissingFieldException(MissingFieldException ex) {

        ErrorDetails detail = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getMissingField());

        return ResponseEntity.badRequest().body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ValidationMessage.MISMATCH_FIELD,
                        Collections.singletonList(detail)
                ));
    }

    // -------------------- Invalid Field --------------------
    @ExceptionHandler(InvalidFieldException.class)
    public ResponseEntity<ResponseWrapper<?>> handleInvalidFieldException(InvalidFieldException ex) {

        ErrorDetails detail = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getInvalidField());

        return ResponseEntity.badRequest().body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ValidationMessage.INVALID_INPUT,
                        Collections.singletonList(detail)
                ));
    }

    // -------------------- Missing Parameter --------------------
    @ExceptionHandler(MissingParameterException.class)
    public ResponseEntity<ResponseWrapper<?>> handleMissingParameterException(MissingParameterException ex) {

        ErrorDetails detail = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getMissingParameter());

        return ResponseEntity.badRequest().body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ValidationMessage.MISSING_PARAMETER,
                        Collections.singletonList(detail)
                ));
    }

    // -------------------- Invalid Endpoint --------------------
//    @ExceptionHandler(InvalidEndpointException.class)
//    public ResponseEntity<ResponseWrapper<?>> handleInvalidEndpoint(InvalidEndpointException ex) {
//
//        ErrorDetails detail = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getInvalidEndpoint());
//
//        return ResponseEntity.badRequest().body(
//                new ResponseWrapper<>(
//                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
//                        ValidationMessage.INVALID_URL,
//                        Collections.singletonList(detail)
//                ));
//    }

    // -------------------- HTTP Method Not Supported --------------------
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ResponseWrapper<?>> handleInvalidHttpMethod(HttpRequestMethodNotSupportedException ex) {

        ErrorDetails detail = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getInvalidHttpMethod());

        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.METHOD_NOT_ALLOWED.getCode(),
                        ValidationMessage.WRONG_API_METHOD,
                        Collections.singletonList(detail)
                ));
    }

    // -------------------- Invalid JSON --------------------
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ResponseWrapper<?>> handleUnreadablePayload(HttpMessageNotReadableException ex) {

        ErrorDetails detail = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getInvalidField());

        return ResponseEntity.badRequest().body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.INVALID_PAYLOAD.getCode(),
                        ValidationMessage.WRONG_JSON,
                        Collections.singletonList(detail)
                ));
    }

    // -------------------- Argument Type Mismatch --------------------
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ResponseWrapper<?>> handleArgumentMismatch(MethodArgumentTypeMismatchException ex) {

        ErrorDetails detail = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getInvalidEndpoint());

        return ResponseEntity.badRequest().body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ValidationMessage.INVALID_URL,
                        Collections.singletonList(detail)
                ));
    }

    // -------------------- Invalid Page Size --------------------
    @ExceptionHandler(InvalidPageSizeException.class)
    public ResponseEntity<ResponseWrapper<?>> handleInvalidPageSize(InvalidPageSizeException ex) {

        ErrorDetails detail = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getEntryNotValid());

        return ResponseEntity.badRequest().body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ex.getMessage(),
                        Collections.singletonList(detail)
                ));
    }

    // -------------------- General Exception --------------------
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseWrapper<?>> handleGeneralException(Exception ex) {

        ErrorDetails detail = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getInternalServerError());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.BAD_REQUEST.getCode(),
                        ValidationMessage.BAD_REQUEST,
                        Collections.singletonList(detail)
                ));
    }

    // -------------------- Token Already Revoked --------------------
    @ExceptionHandler(TokenAlreadyRevokedException.class)
    public ResponseEntity<ResponseWrapper<List<ErrorDetails>>> handleTokenAlreadyRevoked(TokenAlreadyRevokedException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(), ex.getMessage(), errorCodes.getAccessRevoked()  // e.g., "10015"
        );

        ResponseWrapper<List<ErrorDetails>> wrapper = new ResponseWrapper<>(
                RestApiResponseStatusCode.ACCESS_REVOKED.getCode(),
                ValidationMessage.BAD_REQUEST,
                Collections.singletonList(detail)
        );

        return ResponseEntity.badRequest().body(wrapper);
    }

    @ExceptionHandler(TokenInvalidException.class)
    public ResponseEntity<ResponseWrapper<List<ErrorDetails>>> handleTokenInvalid(TokenInvalidException ex) {

        ErrorDetails detail = new ErrorDetails(
                new Date(),
                ex.getMessage(),                // "Invalid token"
                errorCodes.getAccessRevoked()   // same or a different code
        );

        ResponseWrapper<List<ErrorDetails>> wrapper = new ResponseWrapper<>(
                RestApiResponseStatusCode.ACCESS_REVOKED.getCode(),
                ValidationMessage.BAD_REQUEST,
                Collections.singletonList(detail)
        );

        return ResponseEntity.badRequest().body(wrapper);
    }

    @ExceptionHandler(TokenExpiredException.class)
    public ResponseEntity<ResponseWrapper<List<ErrorDetails>>> handleTokenExpired(TokenExpiredException ex) {

        ErrorDetails detail = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getAccessRevoked());

        ResponseWrapper<List<ErrorDetails>> wrapper = new ResponseWrapper<>(
                RestApiResponseStatusCode.ACCESS_REVOKED.getCode(),
                ValidationMessage.BAD_REQUEST,
                Collections.singletonList(detail)
        );

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(wrapper);
    }

    @ExceptionHandler(JwtAuthenticationFailedException.class)
    public ResponseEntity<ResponseWrapper<List<ErrorDetails>>> handleJwtAuthFailed(JwtAuthenticationFailedException ex) {

        ErrorDetails detail = new ErrorDetails(new Date(), ex.getMessage(), errorCodes.getAccessRevoked());

        ResponseWrapper<List<ErrorDetails>> wrapper = new ResponseWrapper<>(
                RestApiResponseStatusCode.ACCESS_REVOKED.getCode(),
                ValidationMessage.BAD_REQUEST,
                Collections.singletonList(detail)
        );

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(wrapper);
    }

}
