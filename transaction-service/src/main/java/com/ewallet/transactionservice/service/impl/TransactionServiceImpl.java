package com.ewallet.transactionservice.service.impl;
import com.ewallet.transactionservice.dto.TransactionRequest;
import com.ewallet.transactionservice.exception.TransactionException;
import com.ewallet.transactionservice.model.Transaction;
import com.ewallet.transactionservice.repository.TransactionRepo;
import com.ewallet.transactionservice.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.*;
import java.util.*;

@Service
public class TransactionServiceImpl implements TransactionService {
    @Autowired private TransactionRepo transactionRepo;
    @Autowired private RestTemplate restTemplate;
    @Value("${customer.service.url}") private String customerServiceUrl;

    private String validateAndGetMobile(String key) {
        try {
            ResponseEntity<Map> resp = restTemplate.getForEntity(
                customerServiceUrl + "/customer/validate?key=" + key, Map.class);
            return (String) resp.getBody().get("mobileNumber");
        } catch (Exception e) { throw new TransactionException("Invalid session key"); }
    }

    @Override
    public Transaction addTransaction(TransactionRequest request) {
        Transaction txn = new Transaction();
        txn.setWalletId(request.getWalletId());
        txn.setType(request.getTransactionType());
        txn.setDate(LocalDate.now());
        txn.setTime(LocalTime.now());
        txn.setAmount(request.getAmount());
        txn.setDescription(request.getDescription());
        txn.setReceiver(request.getReceiver());
        return transactionRepo.save(txn);
    }

    @Override
    public Transaction viewTransaction(String key, Integer transactionId) {
        validateAndGetMobile(key);
        return transactionRepo.findById(transactionId)
            .orElseThrow(() -> new TransactionException("No transaction found with id: " + transactionId));
    }

    @Override
    public List<Transaction> viewAllTransactions(String key) {
        String mobile = validateAndGetMobile(key);
        List<Transaction> list = transactionRepo.findByWalletId(mobile);
        if (list.isEmpty()) throw new TransactionException("No transactions found");
        return list;
    }

    @Override
    public List<Transaction> viewTransactionByDate(String key, String date) {
        String mobile = validateAndGetMobile(key);
        LocalDate localDate = LocalDate.parse(date);
        List<Transaction> list = transactionRepo.findByWalletIdAndDate(mobile, localDate);
        if (list.isEmpty()) throw new TransactionException("No transactions on: " + date);
        return list;
    }

    @Override
    public List<Transaction> viewAllTransactionsByCustomer(String key, String mobileNumber) {
        validateAndGetMobile(key); // must be admin (key validation enough for now)
        List<Transaction> list = transactionRepo.findByWalletId(mobileNumber);
        if (list.isEmpty()) throw new TransactionException("No transactions for: " + mobileNumber);
        return list;
    }

    @Override
    public List<Transaction> viewAllTransactionsByCustomerByDate(String key, String date, String mobileNumber) {
        validateAndGetMobile(key);
        LocalDate localDate = LocalDate.parse(date);
        List<Transaction> list = transactionRepo.findByWalletIdAndDate(mobileNumber, localDate);
        if (list.isEmpty()) throw new TransactionException("No transactions for: " + mobileNumber + " on: " + date);
        return list;
    }
}
