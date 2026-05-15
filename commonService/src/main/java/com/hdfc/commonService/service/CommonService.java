package com.hdfc.commonService.service;

import com.hdfc.commonService.client.AccountClient;
import com.hdfc.commonService.client.LoanClient;
import com.hdfc.commonService.client.TransactionClient;
import com.hdfc.commonService.client.UserClient;
import com.hdfc.commonService.dto.CustomerSummaryDto;
import com.hdfc.commonService.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CommonService {

    private final UserClient userClient;                // ✅ ADD THIS
    private final AccountClient accountClient;
    private final LoanClient loanClient;
    private final TransactionClient transactionClient;

    public CustomerSummaryDto getCustomerSummary(Long userId) {

        // 1️⃣ USER-SERVICE call
        UserDto user = userClient.getUserById(userId);

        String customerId = user.getCustomerId();

        // 2️⃣ Aggregation
        return new CustomerSummaryDto(
                customerId,
                user,
                accountClient.getAccounts(customerId),
                loanClient.getLoans(customerId),
                transactionClient.getTransactions(customerId)
        );
    }
}
