package com.shopcart.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public String onConstraint(Model model) {
        model.addAttribute("error", "Operation blocked: referenced data exists.");
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String onGeneric(Exception e, Model model) {
        model.addAttribute("error", e.getMessage());
        return "error";
    }
}