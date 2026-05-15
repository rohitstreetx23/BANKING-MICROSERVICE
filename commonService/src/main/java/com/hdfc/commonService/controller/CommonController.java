package com.hdfc.commonService.controller;

import com.hdfc.commonService.dto.CustomerSummaryDto;
import com.hdfc.commonService.service.CommonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/common")
@RequiredArgsConstructor
public class CommonController {

    private final CommonService commonService;

    @GetMapping("/user/{id}")          // ✅ ID based
    public ResponseEntity<CustomerSummaryDto> getCustomerSummary(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                commonService.getCustomerSummary(id)
        );
    }
}
