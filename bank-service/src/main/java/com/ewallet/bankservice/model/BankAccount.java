package com.ewallet.bankservice.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity @Data @NoArgsConstructor @AllArgsConstructor
public class BankAccount {
  
	@Id
    @NotBlank @Size(min=10,max=12)
    private String walletId; // customer mobileNumber
    @NotBlank private String accountNo;
    @NotBlank private String ifscCode;
    @NotBlank private String bankName;
    @NotNull @Min(0) private Double balance;
    
    public BankAccount() {
  		// TODO Auto-generated constructor stub
  	}
    
	public BankAccount(@NotBlank @Size(min = 10, max = 12) String walletId, @NotBlank String accountNo,
			@NotBlank String ifscCode, @NotBlank String bankName, @NotNull @Min(0) Double balance) {
		super();
		this.walletId = walletId;
		this.accountNo = accountNo;
		this.ifscCode = ifscCode;
		this.bankName = bankName;
		this.balance = balance;
	}

	public String getWalletId() {
		return walletId;
	}

	public void setWalletId(String walletId) {
		this.walletId = walletId;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}
	
    
}
