package com.ewallet.walletservice.service;
import com.ewallet.walletservice.model.Beneficiary;
import java.util.List;
public interface BeneficiaryService {
    Beneficiary addBeneficiary(String key, Beneficiary beneficiary);
    String deleteBeneficiary(String key, String beneficiaryMobileNumber);
    List<Beneficiary> viewAllBeneficiaries(String key);
}
