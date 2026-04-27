package com.ewallet.transactionservice.repository;
import com.ewallet.transactionservice.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface TransactionRepo extends JpaRepository<Transaction,Integer> {
    List<Transaction> findByWalletId(String walletId);
    List<Transaction> findByWalletIdAndDate(String walletId, LocalDate date);
}
