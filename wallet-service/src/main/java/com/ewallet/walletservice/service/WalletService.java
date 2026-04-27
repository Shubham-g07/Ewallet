package com.ewallet.walletservice.service;
import com.ewallet.walletservice.dto.TransactionResponse;
import com.ewallet.walletservice.model.*;
public interface WalletService {
    Wallet createWallet(String walletId);
    Double showWalletBalance(String key);
    TransactionResponse transferFunds(String key, String targetMobileNumber, Double amount, String description);
    TransactionResponse addMoneyToWallet(String key, Double amount);
    TransactionResponse addMoneyToBank(String key, Double amount);
    TransactionResponse transferFundsToBeneficiary(String key, String beneficiaryMobileNumber, Double amount, String description);
}
