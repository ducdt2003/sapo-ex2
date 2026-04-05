package com.sapo.edu.demo.exception;


import javassist.NotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidInputException.class)
    public String handleInvalid(InvalidInputException e) {
        return "Lỗi validate: " + e.getMessage();
    }

    @ExceptionHandler(Exception.class)
    public String handleOther(Exception e) {
        return "Lỗi hệ thống: " + e.getMessage();
    }

    @ExceptionHandler(NotFoundException.class)
    public String handleNotFound(NotFoundException e) {
        return "Không tìm thấy: " + e.getMessage();
    }
}