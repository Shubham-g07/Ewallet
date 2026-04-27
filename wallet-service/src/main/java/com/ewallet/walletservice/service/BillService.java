package com.ewallet.walletservice.service;
import com.ewallet.walletservice.dto.TransactionResponse;
import com.ewallet.walletservice.model.Bill;
import java.util.List;
public interface BillService {
    TransactionResponse billPayment(String key, Bill bill);
    List<Bill> viewBillPayments(String key);
}
