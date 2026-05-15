package com.hdfc.bank.user_service.ExceptionHandaler;


import com.hdfc.bank.user_service.DTO.ApiResponse;
import org.apache.http.HttpStatus;
import org.springframework.http.HttpRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResourceNotFoundException{

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse>handlerResourceNotFoundException(ResourceNotFoundException e){
        Map map=new HashMap();
        map.put("message",e.getMessage());
        map.put(" success",false);
        map.put("status", HttpStatus.SC_NOT_FOUND);
        return ResponseEntity.status(HttpStatus.SC_NOT_FOUND).body(ApiResponse.builder().build());
    }

}
