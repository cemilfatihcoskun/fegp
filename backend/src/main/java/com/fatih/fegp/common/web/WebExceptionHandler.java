package com.fatih.fegp.common.web;

import com.fatih.fegp.common.error.domain.DomainException;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@ControllerAdvice
public class WebExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(WebExceptionHandler.class);

    @ExceptionHandler(DomainException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public String handleBusinessRule(DomainException ex, HttpServletRequest request, Model model) {
        model.addAttribute("status", 400);
        model.addAttribute("title", "İş Kuralı Hatası");
        model.addAttribute("message", ex.getMessage());
        model.addAttribute("path", request.getRequestURI());
        return "error/error";
    }

    @ExceptionHandler(NoResourceFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(NoResourceFoundException ex, HttpServletRequest request, Model model) {
        model.addAttribute("status", 404);
        model.addAttribute("title", "Bulunamadı");
        model.addAttribute("message", "İstenen kayıt veya sayfa bulunamadı.");
        model.addAttribute("path", request.getRequestURI());
        return "error/error";
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleUnexpected(Exception ex, HttpServletRequest request, Model model) {
        logger.error("Unexpected error at path: {}", request.getRequestURI(), ex);
        model.addAttribute("status", 500);
        model.addAttribute("title", "Beklenmeyen Hata");
        model.addAttribute("message", "İşlem sırasında beklenmeyen bir hata oluştu.");
        model.addAttribute("path", request.getRequestURI());
        return "error/error";
    }
}