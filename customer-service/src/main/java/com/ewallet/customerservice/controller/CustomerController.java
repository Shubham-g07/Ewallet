package com.ewallet.customerservice.controller;
import com.ewallet.customerservice.model.*;
import com.ewallet.customerservice.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired private CustomerService customerService;

    @PostMapping("/add")
    public ResponseEntity<Customer> addCustomer(@Valid @RequestBody Customer customer) {
        return new ResponseEntity<>(customerService.addCustomer(customer), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<Customer> updateCustomer(@RequestParam String key, @Valid @RequestBody Customer customer) {
        return ResponseEntity.ok(customerService.updateCustomer(key, customer));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> removeCustomer(@RequestParam String key, @RequestParam String mobileNumber) {
        return ResponseEntity.ok(customerService.removeCustomer(key, mobileNumber));
    }

    @GetMapping("/view")
    public ResponseEntity<Customer> viewCustomer(@RequestParam String key, @RequestParam String mobileNumber) {
        return ResponseEntity.ok(customerService.viewCustomer(key, mobileNumber));
    }

    @GetMapping("/viewall")
    public ResponseEntity<List<Customer>> viewAllCustomers(@RequestParam String key) {
        return ResponseEntity.ok(customerService.viewAllCustomers(key));
    }
}
