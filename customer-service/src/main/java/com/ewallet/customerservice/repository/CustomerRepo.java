package com.ewallet.customerservice.repository;
import com.ewallet.customerservice.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface CustomerRepo extends JpaRepository<Customer,String> {
    Optional<Customer> findByEmail(String email);
}
