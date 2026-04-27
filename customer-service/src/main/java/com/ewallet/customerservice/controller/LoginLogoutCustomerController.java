package com.ewallet.customerservice.controller;
import com.ewallet.customerservice.model.*;
import com.ewallet.customerservice.service.LoginLogoutCustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class LoginLogoutCustomerController {
    @Autowired private LoginLogoutCustomerService loginService;

    @PostMapping("/login")
    public ResponseEntity<CurrentCustomerSession> login(@Valid @RequestBody User user) {
        return ResponseEntity.ok(loginService.loginCustomer(user));
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestParam String key) {
        return ResponseEntity.ok(loginService.logoutCustomer(key));
    }

    @PostMapping("/authenticate")
    public ResponseEntity<User> authenticate(@Valid @RequestBody User user, @RequestParam String key) {
        return ResponseEntity.ok(loginService.authenticateCustomer(user, key));
    }

    @GetMapping("/validate")
    public ResponseEntity<Customer> validate(@RequestParam String key) {
        return ResponseEntity.ok(loginService.validateCustomer(key));
    }
}
