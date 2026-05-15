package com.hdfc.bank.user_service.Service;

import com.hdfc.bank.user_service.Entity.User;

import java.util.List;

public interface UserService {

    User createUser(User user);

    List<User> getAll();

    User getById(Long id);

    List<User> getByCustomerId(String customerId);

    User updateUserById(Long id, User user);

    void deleteUserById(Long id);
}
