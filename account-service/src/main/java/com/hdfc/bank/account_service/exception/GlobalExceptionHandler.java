package com.hdfc.bank.account_service.exception;



import com.hdfc.bank.account_service.dto.ApiResponse2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse2> handlerResourceNotFoundException(ResourceNotFoundException e) {
        Map map = new HashMap();
        map.put("message0", e.getMessage());
        map.put("scuess0", false);
        map.put("status", HttpStatus.NOT_FOUND);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body((ApiResponse2) map);
    }
}