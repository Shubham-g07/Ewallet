package com.ewallet.customerservice.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class CurrentCustomerSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer currentSessionId;

    private String customerMobileNumber;

    // ✅ Rename the column to avoid MySQL reserved keyword conflict
    @Column(name = "session_key")
    private String key;

    private LocalDateTime localDateTime;
    
    public CurrentCustomerSession() {}

    public CurrentCustomerSession(Integer currentSessionId, String customerMobileNumber, String key,
			LocalDateTime localDateTime) {
		super();
		this.currentSessionId = currentSessionId;
		this.customerMobileNumber = customerMobileNumber;
		this.key = key;
		this.localDateTime = localDateTime;
	}

	// Getters and Setters
    public Integer getCurrentSessionId() {
        return currentSessionId;
    }

    public void setCurrentSessionId(Integer currentSessionId) {
        this.currentSessionId = currentSessionId;
    }

    public String getCustomerMobileNumber() {
        return customerMobileNumber;
    }

    public void setCustomerMobileNumber(String customerMobileNumber) {
        this.customerMobileNumber = customerMobileNumber;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }
}