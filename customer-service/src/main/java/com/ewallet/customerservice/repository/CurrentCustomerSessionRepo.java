package com.ewallet.customerservice.repository;
import com.ewallet.customerservice.model.CurrentCustomerSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface CurrentCustomerSessionRepo extends JpaRepository<CurrentCustomerSession,Integer> {
    Optional<CurrentCustomerSession> findByKey(String key);
    Optional<CurrentCustomerSession> findByCustomerMobileNumber(String mobileNumber);
}
