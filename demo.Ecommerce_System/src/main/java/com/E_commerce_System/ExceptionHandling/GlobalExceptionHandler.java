package com.E_commerce_System.ExceptionHandling;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//We use centralized exception handling using @RestControllerAdvice
@RestControllerAdvice
public class GlobalExceptionHandler {
	

   @ExceptionHandler(ResourceNotFoundException.class)
    public String handleException(ResourceNotFoundException ex) {
        return ex.getMessage();
    }
   

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(RuntimeException ex) {

        Map<String, String> error = new HashMap<>();
        error.put("message", ex.getMessage());

        return ResponseEntity.badRequest().body(error);
    }

   
   @ExceptionHandler(MethodArgumentNotValidException.class)
   public Map<String, String> handleValidation(MethodArgumentNotValidException ex) {

       Map<String, String> errors = new HashMap<>();

       ex.getBindingResult().getFieldErrors().forEach(error -> {
           errors.put(error.getField(), error.getDefaultMessage());
       });

       return errors;
   }


}
