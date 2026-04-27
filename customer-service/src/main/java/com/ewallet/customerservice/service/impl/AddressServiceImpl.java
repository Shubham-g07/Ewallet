package com.ewallet.customerservice.service.impl;
import com.ewallet.customerservice.exception.*;
import com.ewallet.customerservice.model.*;
import com.ewallet.customerservice.repository.*;
import com.ewallet.customerservice.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AddressServiceImpl implements AddressService {
    @Autowired private AddressRepo addressRepo;
    @Autowired private CustomerRepo customerRepo;
    @Autowired private LoginLogoutCustomerService loginService;

    @Override
    public String addAddress(String key, Address address) {
        Customer customer = loginService.validateCustomer(key);
        customer.setAddress(address);
        addressRepo.save(address);
        customerRepo.save(customer);
        return "Address added successfully";
    }

    @Override
    public String updateAddress(String key, Address address) {
        Customer customer = loginService.validateCustomer(key);
        Address old = customer.getAddress();
        customer.setAddress(address);
        addressRepo.save(address);
        customerRepo.save(customer);
        if (old != null) addressRepo.deleteById(old.getAddressId());
        return "Address updated successfully";
    }

    @Override
    public String removeAddress(String key, Integer addressId) {
        loginService.validateCustomer(key);
        if (!addressRepo.existsById(addressId)) throw new CustomerException("No address found with id: " + addressId);
        addressRepo.deleteById(addressId);
        return "Address removed successfully";
    }

    @Override
    public Address viewAddress(String key) {
        Customer customer = loginService.validateCustomer(key);
        if (customer.getAddress() == null) throw new CustomerException("No address added yet");
        return customer.getAddress();
    }

    @Override
    public List<Address> viewAllAddress(String key) {
        List<Address> list = addressRepo.findAll();
        if (list.isEmpty()) throw new CustomerException("No addresses found");
        return list;
    }
}
