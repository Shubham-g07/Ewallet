package com.ewallet.bankservice.repository;
import com.ewallet.bankservice.model.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BankAccountRepo extends JpaRepository<BankAccount,String> {}
