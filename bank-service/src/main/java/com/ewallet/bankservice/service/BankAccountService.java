package com.ewallet.bankservice.service;
import com.ewallet.bankservice.model.BankAccount;
import java.util.List;
public interface BankAccountService {
	String addAccount(String token, String mobileNumber, String bankName,
            String ifscCode, Double balance, String accountNo);
String removeAccount(String token);
BankAccount viewAccount(String token);
Double viewBankBalance(String token);
List<BankAccount> viewAllAccounts(String token);
String deductBalance(String mobileNumber, Double amount);
String creditBalance(String mobileNumber, Double amount);
List<BankAccount> viewAllAccounts();
}
