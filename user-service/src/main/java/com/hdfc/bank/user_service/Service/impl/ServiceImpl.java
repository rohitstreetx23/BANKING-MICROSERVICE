package com.hdfc.bank.user_service.Service.impl;

import com.hdfc.bank.user_service.Entity.User;
import com.hdfc.bank.user_service.Repositry.UserRepository;
import com.hdfc.bank.user_service.Service.UserService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@Service

public class ServiceImpl implements UserService {

//<----------  This is injection Sections ------------>

    @Autowired
    private UserRepository userRepository;

//    @Autowired
//    private RestTemplate restTemplate;

//    private CommonClient commonClient;


//    @Autowired
//    private AccountClient accountClient;
//
//    @Autowired
//   private  TransactionClient transactionClient;
//
//   @Autowired
//   private LoanClient loanClient;


//<-----------This is method Sections---------->

    @Override
    public User createUser(User user) {
        // ❗ customerId manually aayega from request
        return userRepository.save(user);
    }

    @Override
    public List<User> getAll() {
        return userRepository.findAll();
    }

//<===========This is a RestTemplate Method For Using A Microservice Communications=====>


//    @Override
//    public User getById(Long id) {
//
//        User user = userRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        List<Account> accounts =
//                restTemplate.getForObject(
//                        "http://ACCOUNTSERVICE/accounts/customer/" + user.getCustomerId(),
//                        List.class
//                );
//
//        List<Transcation> transactions =
//                restTemplate.getForObject(
//                        "http://TRANSCATIONSERVICE/transactions/customer/" + user.getCustomerId(),
//                        List.class
//                );
//
//        user.setAccounts(accounts);
//        user.setTransactions(transactions);
//
//        return user;
//    }

//=================================================================================================================


//<======Using Feign Client For one to many microservice Communications=====>

    @Override
    public User getById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("Does not have id "));


//// <------------ Feign calls for AccountService---------->
//        user.setAccounts(accountClient.getByCustomerId(user.getCustomerId()));
//
//
//
//
////  <--------- Feign Calls for Transaction service----->
//        user.setTransactions(transactionClient.GetAllTransactionById(user.getCustomerId()));
//
//
//      user.setLoans(loanClient.getLoansByCustomerId(user.getCustomerId()));
//
        return user;
    }


//>>>=============================================================================================================


        @Override
    public List<User> getByCustomerId(String  customerId) {
        return userRepository.findByCustomerId(customerId);
    }

    @Override
    public User updateUserById(Long id, User user) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        existing.setPhoneNumber(user.getPhoneNumber());
        existing.setStatus(user.getStatus());

        return userRepository.save(existing);
    }

    @Override
    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }
}
