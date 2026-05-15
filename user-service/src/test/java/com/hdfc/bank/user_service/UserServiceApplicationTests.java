//package com.hdfc.bank.user_service;
//
//import com.hdfc.bank.account_service.Entity.Account;
//import com.hdfc.bank.transacationService.Entity.Transcation;
//import com.hdfc.bank.user_service.FeignService.LoanClient;
//import com.hdfc.bank.user_service.FeignService.TransactionClient;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//
//
//@SpringBootTest
//class UserServiceApplicationTests {
//
//	@Test
//	void contextLoads() {
//	}
//
//
//
////    @MockBean
//    @MockitoBean
//    private LoanClient accountClient;
//
//    @MockitoBean
//    private TransactionClient transactionClient;
//@Test
////@MockBean
//    void CreateAccountTest(){
//
//       Account account=Account.builder().accountNumber("HDFC999")
//               .customerId("HDFC1008")
//               .balance(BigDecimal.valueOf(6000000))
//               .status("Active")
//               .updateAt(LocalDateTime.now())
//               .build();
//
//        Mockito .when(accountClient.CreateAccount(Mockito.any(Account.class))).thenReturn(account);
//
//        Account saved=accountClient.CreateAccount(account);
//
//        Assertions.assertNotNull(saved);
//        Assertions.assertEquals("HDFC999", saved.getAccountNumber());
//    }
//
//
//
//    @Test
//    void CreateTransactions(){
//
//        Transcation transcation=Transcation.builder().transactionId("HDFC123")
//                .amount(BigDecimal.valueOf(6000)).customerId("HDFC1009").fromAccountNumber("HDFC999")
//                .toAccount_number("ACC200001").transactionType("Transfer").build();
//
//     Mockito.when(transactionClient.createPost(Mockito.any(Transcation.class))).thenReturn(transcation);
//
//        Transcation saved2=transactionClient.createPost(transcation);
//        Assertions.assertNotNull(saved2);
//        Assertions.assertEquals("ACC200001",saved2.getToAccount_number());
//        Assertions.assertEquals("HDFC1009",saved2.getCustomerId());
//
//
//
//    }
//
//}
