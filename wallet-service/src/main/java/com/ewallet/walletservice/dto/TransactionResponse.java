package com.ewallet.walletservice.dto;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;
@Data
public class TransactionResponse {
    private Integer transactionId;
    private String walletId;
    private String type;
    private LocalDate date;
    private LocalTime time;
    private Double amount;
    private String description;
    private String receiver;
}
