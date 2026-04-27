package com.ewallet.walletservice.service.impl;
import com.ewallet.walletservice.dto.*;
import com.ewallet.walletservice.exception.WalletException;
import com.ewallet.walletservice.model.*;
import com.ewallet.walletservice.repository.WalletRepo;
import com.ewallet.walletservice.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class BillServiceImpl implements BillService {
    @Autowired private WalletRepo walletRepo;
    @Autowired private RestTemplate restTemplate;
    @Value("${customer.service.url}") private String customerServiceUrl;
    @Value("${transaction.service.url}") private String transactionServiceUrl;

    private String validateAndGetMobile(String key) {
        try {
            ResponseEntity<Map> resp = restTemplate.getForEntity(
                customerServiceUrl + "/customer/validate?key=" + key, Map.class);
            return (String) resp.getBody().get("mobileNumber");
        } catch (Exception e) { throw new WalletException("Invalid session key"); }
    }

    @Override
    public TransactionResponse billPayment(String key, Bill bill) {
        String mobile = validateAndGetMobile(key);
        Wallet wallet = walletRepo.findById(mobile).orElseThrow(() -> new WalletException("Wallet not found"));
        if (wallet.getBalance() < bill.getAmount())
            throw new WalletException("Insufficient funds. Available: " + wallet.getBalance());
        bill.setPaymentDateTime(LocalDateTime.now());
        wallet.setBalance(wallet.getBalance() - bill.getAmount());
        wallet.getListofBills().add(bill);
        walletRepo.save(wallet);
        TransactionRequest req = new TransactionRequest();
        req.setWalletId(mobile); req.setKey(key); req.setReceiver(bill.getReceiver());
        req.setDescription("Bill Payment: " + bill.getBillType()); req.setTransactionType("Bill Payment");
        req.setAmount(bill.getAmount());
        ResponseEntity<TransactionResponse> resp = restTemplate.postForEntity(
            transactionServiceUrl + "/transaction/addtransaction", req, TransactionResponse.class);
        return resp.getBody();
    }

    @Override
    public List<Bill> viewBillPayments(String key) {
        String mobile = validateAndGetMobile(key);
        Wallet wallet = walletRepo.findById(mobile).orElseThrow(() -> new WalletException("Wallet not found"));
        return wallet.getListofBills();
    }
}
