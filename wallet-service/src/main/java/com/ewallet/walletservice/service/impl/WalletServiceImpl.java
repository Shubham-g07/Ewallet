package com.ewallet.walletservice.service.impl;
import com.ewallet.walletservice.dto.*;
import com.ewallet.walletservice.exception.WalletException;
import com.ewallet.walletservice.model.*;
import com.ewallet.walletservice.repository.*;
import com.ewallet.walletservice.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@Service
public class WalletServiceImpl implements WalletService {
    @Autowired private WalletRepo walletRepo;
    @Autowired private RestTemplate restTemplate;
    @Value("${customer.service.url}") private String customerServiceUrl;
    @Value("${transaction.service.url}") private String transactionServiceUrl;
    @Value("${bank.service.url}") private String bankServiceUrl;

    private String validateAndGetMobile(String key) {
        String url = customerServiceUrl + "/customer/validate?key=" + key;
        try {
            ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
            return (String) response.getBody().get("mobileNumber");
        } catch (Exception e) {
            throw new WalletException("Invalid session key, please login");
        }
    }

    @Override
    public Wallet createWallet(String walletId) {
        if (walletRepo.existsById(walletId)) return walletRepo.findById(walletId).get();
        Wallet wallet = new Wallet();
        wallet.setWalletId(walletId);
        wallet.setBalance(0.0);
        return walletRepo.save(wallet);
    }

    @Override
    public Double showWalletBalance(String key) {
        String mobile = validateAndGetMobile(key);
        Wallet wallet = walletRepo.findById(mobile)
            .orElseThrow(() -> new WalletException("Wallet not found for: " + mobile));
        return wallet.getBalance();
    }

    private TransactionResponse createTransaction(String walletId, String key, String receiver,
            String description, String type, Double amount) {
        TransactionRequest req = new TransactionRequest();
        req.setWalletId(walletId); req.setKey(key); req.setReceiver(receiver);
        req.setDescription(description); req.setTransactionType(type); req.setAmount(amount);
        String url = transactionServiceUrl + "/transaction/addtransaction";
        ResponseEntity<TransactionResponse> resp = restTemplate.postForEntity(url, req, TransactionResponse.class);
        return resp.getBody();
    }

    @Override
    public TransactionResponse transferFunds(String key, String targetMobileNumber, Double amount, String description) {
        String mobile = validateAndGetMobile(key);
        Wallet wallet = walletRepo.findById(mobile)
            .orElseThrow(() -> new WalletException("Source wallet not found"));
        Wallet targetWallet = walletRepo.findById(targetMobileNumber)
            .orElseThrow(() -> new WalletException("Target wallet not found: " + targetMobileNumber));
        if (wallet.getBalance() < amount)
            throw new WalletException("Insufficient funds. Available: " + wallet.getBalance());
        TransactionResponse txn = createTransaction(mobile, key, targetMobileNumber, description, "E-Wallet Transfer", amount);
        wallet.setBalance(wallet.getBalance() - amount);
        targetWallet.setBalance(targetWallet.getBalance() + amount);
        walletRepo.save(wallet);
        walletRepo.save(targetWallet);
        return txn;
    }

    @Override
    public TransactionResponse addMoneyToWallet(String key, Double amount) {
        String mobile = validateAndGetMobile(key);
        Wallet wallet = walletRepo.findById(mobile)
            .orElseThrow(() -> new WalletException("Wallet not found"));
        // Deduct from bank via bank-service
        String bankUrl = bankServiceUrl + "/bankaccount/deduct?mobileNumber=" + mobile + "&amount=" + amount;
        try { restTemplate.postForEntity(bankUrl, null, String.class); }
        catch (Exception e) { throw new WalletException("Bank deduction failed: " + e.getMessage()); }
        TransactionResponse txn = createTransaction(mobile, key, mobile, "Wallet Top-Up", "Bank to Wallet", amount);
        wallet.setBalance(wallet.getBalance() + amount);
        walletRepo.save(wallet);
        return txn;
    }

    @Override
    public TransactionResponse addMoneyToBank(String key, Double amount) {
        String mobile = validateAndGetMobile(key);
        Wallet wallet = walletRepo.findById(mobile)
            .orElseThrow(() -> new WalletException("Wallet not found"));
        if (wallet.getBalance() < amount)
            throw new WalletException("Insufficient wallet balance: " + wallet.getBalance());
        // Add to bank via bank-service
        String bankUrl = bankServiceUrl + "/bankaccount/credit?mobileNumber=" + mobile + "&amount=" + amount;
        try { restTemplate.postForEntity(bankUrl, null, String.class); }
        catch (Exception e) { throw new WalletException("Bank credit failed: " + e.getMessage()); }
        TransactionResponse txn = createTransaction(mobile, key, mobile, "Wallet to Bank Transfer", "Wallet to Bank", amount);
        wallet.setBalance(wallet.getBalance() - amount);
        walletRepo.save(wallet);
        return txn;
    }

    @Override
    public TransactionResponse transferFundsToBeneficiary(String key, String beneficiaryMobileNumber, Double amount, String description) {
        String mobile = validateAndGetMobile(key);
        Wallet wallet = walletRepo.findById(mobile)
            .orElseThrow(() -> new WalletException("Wallet not found"));
        Optional<Beneficiary> optBeneficiary = wallet.getListofBeneficiaries().stream()
            .filter(b -> b.getMobileNumber().equals(beneficiaryMobileNumber)).findFirst();
        if (optBeneficiary.isEmpty()) throw new WalletException("Beneficiary not found: " + beneficiaryMobileNumber);
        Beneficiary beneficiary = optBeneficiary.get();
        // Deduct from bank
        String bankUrl = bankServiceUrl + "/bankaccount/deduct?mobileNumber=" + mobile + "&amount=" + amount;
        try { restTemplate.postForEntity(bankUrl, null, String.class); }
        catch (Exception e) { throw new WalletException("Bank deduction failed: " + e.getMessage()); }
        return createTransaction(mobile, key, beneficiary.getAccountNo(), description, "Beneficiary Transfer", amount);
    }
}
