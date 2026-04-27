package com.ewallet.customerservice.service;
import com.ewallet.customerservice.model.*;
public interface LoginLogoutCustomerService {
    CurrentCustomerSession loginCustomer(User user);
    String logoutCustomer(String key);
    User authenticateCustomer(User user, String key);
    Customer validateCustomer(String key);
}
