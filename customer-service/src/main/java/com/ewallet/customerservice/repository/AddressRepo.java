package com.ewallet.customerservice.repository;
import com.ewallet.customerservice.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AddressRepo extends JpaRepository<Address,Integer> {}
