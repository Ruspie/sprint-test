package com.example.sprint_test.exception.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public String handleExceptions(Exception ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "errors/error";
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity handleMethodArgumentNotValidExceptions(MethodArgumentNotValidException ex, Model model) {
        StringBuilder message = new StringBuilder();

        ex.getBindingResult().getFieldErrors()
                .forEach((error) ->
                        message
                                .append(error.getObjectName())
                                .append(": ")
                                .append(error.getField())
                                .append(": ")
                                .append(error.getDefaultMessage())
                                .append(System.lineSeparator()));

        return new  ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
    }

}
