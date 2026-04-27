package com.ewallet.walletservice.model;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Entity @Data @NoArgsConstructor @AllArgsConstructor
public class Wallet {
    @Id
    private String walletId; // same as customer mobileNumber

    private Double balance = 0.0;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Beneficiary> listofBeneficiaries = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name="wallet_bills", joinColumns=@JoinColumn(name="wallet_id"))
    private List<Bill> listofBills = new ArrayList<>();

	public String getWalletId() {
		return walletId;
	}

	public void setWalletId(String walletId) {
		this.walletId = walletId;
	}

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public List<Beneficiary> getListofBeneficiaries() {
		return listofBeneficiaries;
	}

	public void setListofBeneficiaries(List<Beneficiary> listofBeneficiaries) {
		this.listofBeneficiaries = listofBeneficiaries;
	}

	public List<Bill> getListofBills() {
		return listofBills;
	}

	public void setListofBills(List<Bill> listofBills) {
		this.listofBills = listofBills;
	}

	
}
