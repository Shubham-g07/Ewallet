package com.ewallet.walletservice.controller;
import com.ewallet.walletservice.dto.TransactionResponse;
import com.ewallet.walletservice.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wallet")
public class WalletController {
    @Autowired private WalletService walletService;

    @PostMapping("/create")
    public ResponseEntity<?> createWallet(@RequestParam String walletId) {
        return new ResponseEntity<>(walletService.createWallet(walletId), HttpStatus.CREATED);
    }

    @GetMapping("/balance")
    public ResponseEntity<Double> getBalance(@RequestParam String key) {
        return ResponseEntity.ok(walletService.showWalletBalance(key));
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponse> transfer(@RequestParam String key,
            @RequestParam String targetMobileNumber, @RequestParam Double amount,
            @RequestParam String description) {
        return new ResponseEntity<>(walletService.transferFunds(key, targetMobileNumber, amount, description), HttpStatus.ACCEPTED);
    }

    @PostMapping("/transfer/towallet")
    public ResponseEntity<TransactionResponse> addMoneyToWallet(@RequestParam String key, @RequestParam Double amount) {
        return new ResponseEntity<>(walletService.addMoneyToWallet(key, amount), HttpStatus.ACCEPTED);
    }

    @PostMapping("/transfer/tobank")
    public ResponseEntity<TransactionResponse> addMoneyToBank(@RequestParam String key, @RequestParam Double amount) {
        return new ResponseEntity<>(walletService.addMoneyToBank(key, amount), HttpStatus.ACCEPTED);
    }

    @PostMapping("/transfertobeneficiary")
    public ResponseEntity<TransactionResponse> transferToBeneficiary(@RequestParam String key,
            @RequestParam String beneficiaryMobileNumber, @RequestParam Double amount, @RequestParam String description) {
        return new ResponseEntity<>(walletService.transferFundsToBeneficiary(key, beneficiaryMobileNumber, amount, description), HttpStatus.ACCEPTED);
    }
}
