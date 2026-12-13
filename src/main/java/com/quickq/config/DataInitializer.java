
package com.quickq.config;

import com.quickq.entity.BankService;
import com.quickq.entity.User;
import com.quickq.repository.BankServiceRepository;
import com.quickq.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

 @Bean
 CommandLineRunner seed(
         BankServiceRepository services,
         UserRepository users,
         PasswordEncoder encoder) {

  return args -> {

   // Create admin only if it does not already exist
   if (!users.existsByEmail("admin@quickq.com")) {

    User admin = new User();
    admin.setName("QuickQ Admin");
    admin.setEmail("admin@quickq.com");
    admin.setMobile("9999999999");
    admin.setPassword(encoder.encode("Admin@123"));
    admin.setRole("ADMIN");

    users.save(admin);

    System.out.println("Default admin account created successfully!");
   }

   // Create default bank services only if none exist
   if (services.count() == 0) {

    BankService service1 = new BankService();
    service1.setServiceName("Cash Deposit");
    service1.setServiceCode("CASH_DEPOSIT");
    service1.setAverageTime(10);
    service1.setDescription("Deposit cash into your bank account");
    service1.setStatus("ACTIVE");
    services.save(service1);

    BankService service2 = new BankService();
    service2.setServiceName("Cash Withdrawal");
    service2.setServiceCode("CASH_WITHDRAWAL");
    service2.setAverageTime(10);
    service2.setDescription("Withdraw cash from your bank account");
    service2.setStatus("ACTIVE");
    services.save(service2);

    BankService service3 = new BankService();
    service3.setServiceName("Account Opening");
    service3.setServiceCode("ACCOUNT_OPENING");
    service3.setAverageTime(20);
    service3.setDescription("Open a new bank account");
    service3.setStatus("ACTIVE");
    services.save(service3);

    BankService service4 = new BankService();
    service4.setServiceName("Passbook Update");
    service4.setServiceCode("PASSBOOK_UPDATE");
    service4.setAverageTime(5);
    service4.setDescription("Update your bank passbook");
    service4.setStatus("ACTIVE");
    services.save(service4);

    System.out.println("Default bank services created successfully!");
   }
  };
 }
}
