package com.ewallet.walletservice.controller;
import com.ewallet.walletservice.model.Beneficiary;
import com.ewallet.walletservice.service.BeneficiaryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/beneficiary")
public class BeneficiaryController {
    @Autowired private BeneficiaryService beneficiaryService;

    @PostMapping("/add")
    public ResponseEntity<Beneficiary> add(@RequestParam String key, @Valid @RequestBody Beneficiary beneficiary) {
        return new ResponseEntity<>(beneficiaryService.addBeneficiary(key, beneficiary), HttpStatus.CREATED);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> delete(@RequestParam String key, @RequestParam String beneficiaryMobileNumber) {
        return ResponseEntity.ok(beneficiaryService.deleteBeneficiary(key, beneficiaryMobileNumber));
    }

    @GetMapping("/viewall")
    public ResponseEntity<List<Beneficiary>> viewAll(@RequestParam String key) {
        return ResponseEntity.ok(beneficiaryService.viewAllBeneficiaries(key));
    }
}
