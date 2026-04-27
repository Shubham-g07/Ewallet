package com.ewallet.bankservice.service.impl;
import com.ewallet.bankservice.exception.BankException;
import com.ewallet.bankservice.model.BankAccount;
import com.ewallet.bankservice.repository.BankAccountRepo;
import com.ewallet.bankservice.service.BankAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@Service
public class BankAccountServiceImpl implements BankAccountService {
    @Autowired private BankAccountRepo bankAccountRepo;
    @Autowired private RestTemplate restTemplate;
    @Value("${customer.service.url}") private String customerServiceUrl;

    private String validateAndGetMobile(String key) {
        try {
            ResponseEntity<Map> resp = restTemplate.getForEntity(
                customerServiceUrl + "/customer/validate?key=" + key, Map.class);
            return (String) resp.getBody().get("mobileNumber");
        } catch (Exception e) { throw new BankException("Invalid session key"); }
    }

    @Override
    public String addAccount(String key, String mobileNumber, String bankName, String ifscCode, Double balance, String accountNo) {
        String mobile = validateAndGetMobile(key);
        if (!mobile.equals(mobileNumber)) throw new BankException("Mobile number mismatch");
        BankAccount account = new BankAccount(mobile, accountNo, ifscCode, bankName, balance);
        bankAccountRepo.save(account);
        return "Bank account added successfully";
    }

    @Override
    public String removeAccount(String key) {
        String mobile = validateAndGetMobile(key);
        if (!bankAccountRepo.existsById(mobile)) throw new BankException("No bank account found for: " + mobile);
        bankAccountRepo.deleteById(mobile);
        return "Bank account removed successfully";
    }

    @Override
    public BankAccount viewAccount(String key) {
        String mobile = validateAndGetMobile(key);
        return bankAccountRepo.findById(mobile).orElseThrow(() -> new BankException("No bank account found for: " + mobile));
    }

    @Override
    public Double viewBankBalance(String key) {
        return viewAccount(key).getBalance();
    }

    @Override
    public List<BankAccount> viewAllAccounts() {
        List<BankAccount> list = bankAccountRepo.findAll();
        if (list.isEmpty()) throw new BankException("No bank accounts found");
        return list;
    }

    @Override
    public String deductBalance(String mobileNumber, Double amount) {
        BankAccount account = bankAccountRepo.findById(mobileNumber)
            .orElseThrow(() -> new BankException("No bank account for: " + mobileNumber));
        if (account.getBalance() < amount)
            throw new BankException("Insufficient balance. Available: " + account.getBalance());
        account.setBalance(account.getBalance() - amount);
        bankAccountRepo.save(account);
        return "Deducted " + amount + " from bank account";
    }

    @Override
    public String creditBalance(String mobileNumber, Double amount) {
        BankAccount account = bankAccountRepo.findById(mobileNumber)
            .orElseThrow(() -> new BankException("No bank account for: " + mobileNumber));
        account.setBalance(account.getBalance() + amount);
        bankAccountRepo.save(account);
        return "Credited " + amount + " to bank account";
    }

	@Override
	public List<BankAccount> viewAllAccounts(String token) {
		// TODO Auto-generated method stub
		return null;
	}
}