package com.ewallet.customerservice.service;
import com.ewallet.customerservice.model.Address;
import java.util.List;
public interface AddressService {
    String addAddress(String key, Address address);
    String updateAddress(String key, Address address);
    String removeAddress(String key, Integer addressId);
    Address viewAddress(String key);
    List<Address> viewAllAddress(String key);
}
