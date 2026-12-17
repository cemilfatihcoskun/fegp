package com.fatih.fegp.common.web;

import com.fatih.fegp.common.error.domain.DomainException;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;
import java.util.List;

//@RestControllerAdvice
public class GlobalExceptionHandlerRest {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandlerRest.class);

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
    @ExceptionHandler(DomainException.class)
    public ProblemDetail handleBusinessRule(DomainException exception,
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
