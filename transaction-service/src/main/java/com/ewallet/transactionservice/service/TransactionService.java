package com.ewallet.transactionservice.service;
import com.ewallet.transactionservice.dto.TransactionRequest;
import com.ewallet.transactionservice.model.Transaction;
import java.util.List;
public interface TransactionService {
    Transaction addTransaction(TransactionRequest request);
    Transaction viewTransaction(String key, Integer transactionId);
    List<Transaction> viewAllTransactions(String key);
    List<Transaction> viewTransactionByDate(String key, String date);
    List<Transaction> viewAllTransactionsByCustomer(String key, String mobileNumber);
    List<Transaction> viewAllTransactionsByCustomerByDate(String key, String date, String mobileNumber);
}
