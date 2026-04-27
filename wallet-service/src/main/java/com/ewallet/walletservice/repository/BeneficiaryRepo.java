package com.ewallet.walletservice.repository;
import com.ewallet.walletservice.model.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BeneficiaryRepo extends JpaRepository<Beneficiary,Integer> {}
