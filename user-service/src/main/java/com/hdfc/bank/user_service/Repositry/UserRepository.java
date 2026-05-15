package com.hdfc.bank.user_service.Repositry;
import com.hdfc.bank.user_service.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserRepository extends JpaRepository<User,Long> {

    List<User> findByCustomerId(String customerId);
}
