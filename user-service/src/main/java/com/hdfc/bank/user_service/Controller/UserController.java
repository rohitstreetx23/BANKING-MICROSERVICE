package com.hdfc.bank.user_service.Controller;

import com.hdfc.bank.user_service.DTO.UserResponseDto;
import com.hdfc.bank.user_service.Entity.User;
import com.hdfc.bank.user_service.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController{

    @Autowired
    private UserService userService;

    // ✅ CREATE
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.createUser(user));
    }

    // ✅ GET ALL
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAll());
    }

    // ✅ GET BY ID (AGGREGATION)
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
        User user=userService.getById(id);

        UserResponseDto dto=new UserResponseDto();
        dto.setId(user.getId());
        dto.setCustomerId(user.getCustomerId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());

        return ResponseEntity.ok(dto);
    }

    // ✅ GET BY CUSTOMER ID
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<User>> getByCustomerId(
            @PathVariable String customerId) {
        return ResponseEntity.ok(userService.getByCustomerId(customerId));
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable Long id,
            @RequestBody User user) {
        return ResponseEntity.ok(userService.updateUserById(id, user));
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.deleteUserById(id);
        return ResponseEntity.ok("User deleted");

    }
        @Value("${server.port}")
                public String port;

        @GetMapping("/hello")
                public String hello(){
            return "hello from userService running on port:"+port;
        }
    }

