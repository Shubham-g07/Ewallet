package com.ewallet.customerservice.controller;
import com.ewallet.customerservice.model.Address;
import com.ewallet.customerservice.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {
    @Autowired private AddressService addressService;

    @PostMapping("/addAddress")
    public ResponseEntity<String> addAddress(@RequestParam String key, @Valid @RequestBody Address address) {
        return new ResponseEntity<>(addressService.addAddress(key, address), HttpStatus.CREATED);
    }

    @PutMapping("/updateAddress")
    public ResponseEntity<String> updateAddress(@RequestParam String key, @Valid @RequestBody Address address) {
        return ResponseEntity.ok(addressService.updateAddress(key, address));
    }

    @DeleteMapping("/deleteAddress")
    public ResponseEntity<String> removeAddress(@RequestParam String key, @RequestParam Integer addressId) {
        return ResponseEntity.ok(addressService.removeAddress(key, addressId));
    }

    @GetMapping("/viewAddress")
    public ResponseEntity<Address> viewAddress(@RequestParam String key) {
        return ResponseEntity.ok(addressService.viewAddress(key));
    }

    @GetMapping("/allAddresses")
    public ResponseEntity<List<Address>> viewAllAddresses(@RequestParam String key) {
        return ResponseEntity.ok(addressService.viewAllAddress(key));
    }
}
