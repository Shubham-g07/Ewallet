package com.ewallet.customerservice.repository;
import com.ewallet.customerservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepo extends JpaRepository<User,String> {}
