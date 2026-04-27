package com.ewallet.transactionservice.controller;
import com.ewallet.transactionservice.dto.TransactionRequest;
import com.ewallet.transactionservice.model.Transaction;
import com.ewallet.transactionservice.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/transaction")
public class TransactionController {
    @Autowired private TransactionService transactionService;

    @PostMapping("/addtransaction")
    public ResponseEntity<Transaction> add(@RequestBody TransactionRequest request) {
        return new ResponseEntity<>(transactionService.addTransaction(request), HttpStatus.CREATED);
    }

    @GetMapping("/view")
    public ResponseEntity<Transaction> view(@RequestParam String key, @RequestParam Integer transactionId) {
        return ResponseEntity.ok(transactionService.viewTransaction(key, transactionId));
    }

    @GetMapping("/viewall")
    public ResponseEntity<List<Transaction>> viewAll(@RequestParam String key) {
        return ResponseEntity.ok(transactionService.viewAllTransactions(key));
    }

    @GetMapping("/viewall/date")
    public ResponseEntity<List<Transaction>> viewByDate(@RequestParam String key, @RequestParam String date) {
        return ResponseEntity.ok(transactionService.viewTransactionByDate(key, date));
    }

    @GetMapping("/view/customer")
    public ResponseEntity<List<Transaction>> viewByCustomer(@RequestParam String key, @RequestParam String mobileNumber) {
        return ResponseEntity.ok(transactionService.viewAllTransactionsByCustomer(key, mobileNumber));
    }

    @GetMapping("/view/customer/date")
    public ResponseEntity<List<Transaction>> viewByCustomerAndDate(@RequestParam String key,
            @RequestParam String date, @RequestParam String mobileNumber) {
        return ResponseEntity.ok(transactionService.viewAllTransactionsByCustomerByDate(key, date, mobileNumber));
    }
}
