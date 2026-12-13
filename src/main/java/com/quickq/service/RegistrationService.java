package com.quickq.service;
import com.quickq.entity.User;
import com.quickq.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class RegistrationService {
 private final UserRepository users; private final PasswordEncoder encoder;
 public RegistrationService(UserRepository u,PasswordEncoder e){users=u;encoder=e;}
 public void register(User user){
  if(users.existsByEmail(user.getEmail())) throw new IllegalArgumentException("Email is already registered.");
  user.setRole("CUSTOMER"); user.setPassword(encoder.encode(user.getPassword())); users.save(user);
 }
}
