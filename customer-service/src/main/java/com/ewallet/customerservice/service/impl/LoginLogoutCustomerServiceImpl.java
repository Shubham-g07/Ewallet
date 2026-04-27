package com.ewallet.customerservice.service.impl;
import com.ewallet.customerservice.exception.*;
import com.ewallet.customerservice.model.*;
import com.ewallet.customerservice.repository.*;
import com.ewallet.customerservice.service.LoginLogoutCustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class LoginLogoutCustomerServiceImpl implements LoginLogoutCustomerService {
    @Autowired private CustomerRepo customerRepo;
    @Autowired private CurrentCustomerSessionRepo sessionRepo;
    @Autowired private UserRepo userRepo;

    @Override
    public CurrentCustomerSession loginCustomer(User user) {
        Optional<User> optUser = userRepo.findById(user.getId());
        if (optUser.isEmpty()) throw new LoginException("No user found with id: " + user.getId());
        User dbUser = optUser.get();
        if (!dbUser.getPassword().equals(user.getPassword())) throw new LoginException("Invalid password");
        Optional<CurrentCustomerSession> existing = sessionRepo.findByCustomerMobileNumber(user.getId());
        if (existing.isPresent()) throw new LoginException("Customer already logged in");
        String key = String.valueOf(100000 + new Random().nextInt(900000));
        CurrentCustomerSession session = new CurrentCustomerSession(null, user.getId(), key, LocalDateTime.now());
        return sessionRepo.save(session);
    }

    @Override
    public String logoutCustomer(String key) {
        Optional<CurrentCustomerSession> opt = sessionRepo.findByKey(key);
        if (opt.isEmpty()) throw new LoginException("Invalid session key");
        sessionRepo.delete(opt.get());
        return "Logged out successfully";
    }

    @Override
    public User authenticateCustomer(User user, String key) {
        Optional<CurrentCustomerSession> opt = sessionRepo.findByKey(key);
        if (opt.isEmpty()) throw new LoginException("Invalid session key");
        Optional<User> optUser = userRepo.findById(user.getId());
        if (optUser.isEmpty()) throw new LoginException("User not found");
        User dbUser = optUser.get();
        if (!dbUser.getPassword().equals(user.getPassword())) throw new LoginException("Invalid credentials");
        return dbUser;
    }

    @Override
    public Customer validateCustomer(String key) {
        Optional<CurrentCustomerSession> opt = sessionRepo.findByKey(key);
        if (opt.isEmpty()) throw new LoginException("Invalid session key, please login");
        String mobile = opt.get().getCustomerMobileNumber();
        return customerRepo.findById(mobile).orElseThrow(() -> new CustomerException("Customer not found"));
    }
}
