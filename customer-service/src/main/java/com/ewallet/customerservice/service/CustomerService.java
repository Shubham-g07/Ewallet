package com.ewallet.customerservice.service;
import com.ewallet.customerservice.model.*;
import java.util.List;
public interface CustomerService {
    Customer addCustomer(Customer customer);
    Customer updateCustomer(String key, Customer customer);
    String removeCustomer(String key, String mobileNumber);
    Customer viewCustomer(String key, String mobileNumber);
    List<Customer> viewAllCustomers(String key);
}
