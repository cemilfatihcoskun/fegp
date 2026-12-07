package com.fatih.fegp.common.web;

import com.fatih.fegp.common.error.domain.BusinessRuleException;
import com.fatih.fegp.common.error.domain.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // System Errors
    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpected(Exception exception, HttpServletRequest request) {
        logger.error("Unexpected error occured at path: {}", request.getRequestURI(), exception);
        return new ProblemMaker(
                "unknown-error",
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Unknown Error",
                request.getRequestURI()
        );
    }

    // Business Errors
    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleNotFound(ResourceNotFoundException exception,
                                        HttpServletRequest request) {
        return new ProblemMaker(
                "resource-not-found-error",
                HttpStatus.NOT_FOUND,
                exception.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler(BusinessRuleException.class)
    public ProblemDetail handleBusinessRule(BusinessRuleException exception,
                                            HttpServletRequest request) {
        return new ProblemMaker(
                "business-rule-error",
                HttpStatus.UNPROCESSABLE_CONTENT,
                exception.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail handleHttpMessageNotReadable(HttpMessageNotReadableException exception,
                                                      HttpServletRequest request) {
        // TODO: Tell the invalid field if there is any to the client
        return new ProblemMaker(
                "parsing-error",
                HttpStatus.BAD_REQUEST,
                "Malformed JSON or Invalid Field Error",
                request.getRequestURI()
        );
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException exception,
                                          HttpServletRequest request) {
        List<Violation> violations = new ArrayList<>();
        for (FieldError error : exception.getFieldErrors()) {
            violations.add(new Violation(error.getField(), error.getDefaultMessage()));
        }
        return new ProblemMaker(
                "validation-error",
                HttpStatus.BAD_REQUEST,
                "Validation Error",
                request.getRequestURI(),
               violations
        );
    }
}
