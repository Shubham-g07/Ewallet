package com.ewallet.walletservice.service.impl;
import com.ewallet.walletservice.exception.WalletException;
import com.ewallet.walletservice.model.*;
import com.ewallet.walletservice.repository.*;
import com.ewallet.walletservice.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import java.util.*;

@Service
public class BeneficiaryServiceImpl implements BeneficiaryService {
    @Autowired private WalletRepo walletRepo;
    @Autowired private BeneficiaryRepo beneficiaryRepo;
    @Autowired private RestTemplate restTemplate;
    @Value("${customer.service.url}") private String customerServiceUrl;

    private String validateAndGetMobile(String key) {
        try {
            ResponseEntity<Map> resp = restTemplate.getForEntity(
                customerServiceUrl + "/customer/validate?key=" + key, Map.class);
            return (String) resp.getBody().get("mobileNumber");
        } catch (Exception e) { throw new WalletException("Invalid session key"); }
    }

    @Override
    public Beneficiary addBeneficiary(String key, Beneficiary beneficiary) {
        String mobile = validateAndGetMobile(key);
        Wallet wallet = walletRepo.findById(mobile).orElseThrow(() -> new WalletException("Wallet not found"));
        boolean exists = wallet.getListofBeneficiaries().stream()
            .anyMatch(b -> b.getMobileNumber().equals(beneficiary.getMobileNumber()));
        if (exists) throw new WalletException("Beneficiary already exists: " + beneficiary.getMobileNumber());
        beneficiaryRepo.save(beneficiary);
        wallet.getListofBeneficiaries().add(beneficiary);
        walletRepo.save(wallet);
        return beneficiary;
    }

    @Override
    public String deleteBeneficiary(String key, String beneficiaryMobileNumber) {
        String mobile = validateAndGetMobile(key);
        Wallet wallet = walletRepo.findById(mobile).orElseThrow(() -> new WalletException("Wallet not found"));
        Beneficiary toRemove = wallet.getListofBeneficiaries().stream()
            .filter(b -> b.getMobileNumber().equals(beneficiaryMobileNumber))
            .findFirst().orElseThrow(() -> new WalletException("Beneficiary not found: " + beneficiaryMobileNumber));
        wallet.getListofBeneficiaries().remove(toRemove);
        walletRepo.save(wallet);
        beneficiaryRepo.delete(toRemove);
        return "Beneficiary deleted successfully";
    }

    @Override
    public List<Beneficiary> viewAllBeneficiaries(String key) {
        String mobile = validateAndGetMobile(key);
        Wallet wallet = walletRepo.findById(mobile).orElseThrow(() -> new WalletException("Wallet not found"));
        List<Beneficiary> list = wallet.getListofBeneficiaries();
        if (list.isEmpty()) throw new WalletException("No beneficiaries found");
        return list;
    }
}
