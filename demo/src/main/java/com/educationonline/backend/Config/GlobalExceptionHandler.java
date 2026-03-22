package com.educationonline.backend.Config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


     @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(Exception ex) {

        System.out.println("========= ERROR =========");
        ex.printStackTrace();   
        System.out.println("=========================");

        return ResponseEntity.badRequest().body(ex.getMessage());
    }
   


}
