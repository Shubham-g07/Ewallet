package com.ewallet.walletservice.controller;
import com.ewallet.walletservice.dto.TransactionResponse;
import com.ewallet.walletservice.model.Bill;
import com.ewallet.walletservice.service.BillService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/bill")
public class BillPaymentController {
    @Autowired private BillService billService;

    @PostMapping("/payment")
    public ResponseEntity<TransactionResponse> pay(@RequestParam String key, @Valid @RequestBody Bill bill) {
        return new ResponseEntity<>(billService.billPayment(key, bill), HttpStatus.ACCEPTED);
    }

    @GetMapping("/view/allpayments")
    public ResponseEntity<List<Bill>> viewAll(@RequestParam String key) {
        return ResponseEntity.ok(billService.viewBillPayments(key));
    }
}
