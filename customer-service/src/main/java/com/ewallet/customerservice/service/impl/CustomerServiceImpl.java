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
public class CustomerServiceImpl implements CustomerService {
    @Autowired private CustomerRepo customerRepo;
    @Autowired private UserRepo userRepo;
    @Autowired private LoginLogoutCustomerService loginService;

    @Override
    public Customer addCustomer(Customer customer) {
        if (customerRepo.existsById(customer.getMobileNumber()))
            throw new CustomerException("Customer already registered with mobile: " + customer.getMobileNumber());
        // Create user record for authentication
        User user = new User();
        user.setId(customer.getMobileNumber());
        user.setPassword(customer.getPassword());
        user.setRole("CUSTOMER");
        userRepo.save(user);
        // Set walletId same as mobileNumber (wallet-service will create wallet)
        customer.setWalletId(customer.getMobileNumber());
        return customerRepo.save(customer);
    }

    @Override
    public Customer updateCustomer(String key, Customer customer) {
        Customer existing = loginService.validateCustomer(key);
        existing.setFirstName(customer.getFirstName());
        existing.setLastName(customer.getLastName());
        existing.setEmail(customer.getEmail());
        if (customer.getAddress() != null) existing.setAddress(customer.getAddress());
        return customerRepo.save(existing);
    }

    @Override
    public String removeCustomer(String key, String mobileNumber) {
        loginService.validateCustomer(key);
        customerRepo.deleteById(mobileNumber);
        return "Customer removed successfully";
    }

    @Override
    public Customer viewCustomer(String key, String mobileNumber) {
        loginService.validateCustomer(key);
        return customerRepo.findById(mobileNumber)
            .orElseThrow(() -> new CustomerException("No customer found with mobile: " + mobileNumber));
    }

    @Override
    public List<Customer> viewAllCustomers(String key) {
        List<Customer> list = customerRepo.findAll();
        if (list.isEmpty()) throw new CustomerException("No customers found");
        return list;
    }
}
