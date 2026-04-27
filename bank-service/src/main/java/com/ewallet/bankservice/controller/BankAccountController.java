package com.ewallet.bankservice.controller;
import com.ewallet.bankservice.model.BankAccount;
import com.ewallet.bankservice.service.BankAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/bankaccount")
public class BankAccountController {
    @Autowired private BankAccountService bankAccountService;

    @PostMapping("/add")
    public ResponseEntity<String> add(
            @RequestHeader("Authorization") String token,
            @RequestParam String mobileNumber,
            @RequestParam String bankName,
            @RequestParam String ifscCode,
            @RequestParam Double balance,
            @RequestParam String accountNo) {
        return new ResponseEntity<>(
            bankAccountService.addAccount(token, mobileNumber, bankName, ifscCode, balance, accountNo),
            HttpStatus.CREATED);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> delete(@RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(bankAccountService.removeAccount(token));
    }

    @GetMapping("/view")
    public ResponseEntity<BankAccount> view(@RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(bankAccountService.viewAccount(token));
    }

    @GetMapping("/view/balance")
    public ResponseEntity<Double> viewBalance(@RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(bankAccountService.viewBankBalance(token));
    }

    @GetMapping("/viewallaccounts")
    public ResponseEntity<List<BankAccount>> viewAll(@RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(bankAccountService.viewAllAccounts(token));
    }

    // Internal endpoints — no token needed (called by wallet-service)
    @PostMapping("/deduct")
    public ResponseEntity<String> deduct(@RequestParam String mobileNumber, @RequestParam Double amount) {
        return ResponseEntity.ok(bankAccountService.deductBalance(mobileNumber, amount));
    }

    @PostMapping("/credit")
    public ResponseEntity<String> credit(@RequestParam String mobileNumber, @RequestParam Double amount) {
        return ResponseEntity.ok(bankAccountService.creditBalance(mobileNumber, amount));
    }
}
