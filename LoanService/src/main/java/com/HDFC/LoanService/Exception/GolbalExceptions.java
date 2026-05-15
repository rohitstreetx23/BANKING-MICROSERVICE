package com.HDFC.LoanService.Exception;


import com.HDFC.LoanService.DTO.ApiResponse4;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GolbalExceptions extends ResourceNotFoundException{

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse4> handlerResourceNotFoundException(ResourceNotFoundException e){
        Map map=new HashMap();
        map.put("message",e.getMessage());
        map.put(" success",false);
        map.put("Status", HttpStatus.NOT_FOUND);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse4.builder().build());
    }
    }

