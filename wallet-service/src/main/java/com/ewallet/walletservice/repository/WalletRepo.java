package com.ewallet.walletservice.repository;
import com.ewallet.walletservice.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
public interface WalletRepo extends JpaRepository<Wallet,String> {}
