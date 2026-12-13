
package com.quickq.controller;

import com.quickq.entity.QueueToken;
import com.quickq.entity.User;
import com.quickq.repository.UserRepository;
import com.quickq.repository.BankServiceRepository;
import com.quickq.repository.QueueTokenRepository;
import com.quickq.service.RegistrationService;
import com.quickq.service.QueueService;
import com.quickq.service.EmailService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.*;
import java.util.Comparator;
import java.util.List;

@Controller
public class PageController {

 private final UserRepository users;
 private final BankServiceRepository services;
 private final QueueTokenRepository tokens;
 private final RegistrationService registration;
 private final QueueService queue;
 private final EmailService emailService;

 public PageController(
         UserRepository u,
         BankServiceRepository s,
         QueueTokenRepository t,
         RegistrationService r,
         QueueService q,
         EmailService emailService) {

  users = u;
  services = s;
  tokens = t;
  registration = r;
  queue = q;
  this.emailService = emailService;
 }

 // HOME PAGE

 @GetMapping("/")
 public String home(Model m) {
  m.addAttribute("services", queue.activeServices());
  return "index";
 }

 // LOGIN PAGE

 @GetMapping("/login")
 public String login() {
  return "login";
 }

 // REGISTRATION PAGE

 @GetMapping("/register")
 public String register(Model m) {
  m.addAttribute("user", new User());
  return "register";
 }

 @PostMapping("/register")
 public String registerPost(
         @ModelAttribute User user,
         @RequestParam String confirmPassword,
         RedirectAttributes ra) {

  if (!user.getPassword().equals(confirmPassword)) {
   ra.addFlashAttribute("error", "Passwords do not match.");
   return "redirect:/register";
  }

  try {
   registration.register(user);
   ra.addFlashAttribute("success", "Account created. Please log in.");
   return "redirect:/login";

  } catch (IllegalArgumentException e) {
   ra.addFlashAttribute("error", e.getMessage());
   return "redirect:/register";
  }
 }

 // GET CURRENT LOGGED-IN USER

 private User current(Authentication auth) {
  return users.findByEmail(auth.getName()).orElseThrow();
 }

 // CUSTOMER DASHBOARD
 @GetMapping("/customer")
 public String customer(Authentication auth, Model m) {

  User u = current(auth);

  var customerTokens =
          tokens.findByUserIdOrderByBookingTimeDesc(u.getId());

  java.util.Map<Long, QueueToken> servingTokens =
          new java.util.HashMap<>();

  for (var service : queue.activeServices()) {

   tokens.findFirstByServiceIdAndStatusOrderByBookingTimeAsc(
           service.getId(), "CALLED"
   ).ifPresent(token ->
           servingTokens.put(service.getId(), token)
   );
  }

  m.addAttribute("user", u);
  m.addAttribute("services", queue.activeServices());
  m.addAttribute("tokens", customerTokens);
  m.addAttribute("queueService", queue);
  m.addAttribute("currentlyServing", servingTokens);

  return "customer";
 }

 // CUSTOMER BOOKING WITH EMAIL NOTIFICATION

 @PostMapping("/customer/book")
 public String book(
         @RequestParam Long serviceId,
         Authentication auth,
         RedirectAttributes ra) {

  User user = current(auth);

  var token = queue.book(user, serviceId);

  try {
   emailService.sendBookingEmails(user, token);

   ra.addFlashAttribute(
           "success",
           "Your token is " + token.getTokenNumber()
                   + ". Email notification attempted."
   );

  } catch (Exception e) {

   ra.addFlashAttribute(
           "success",
           "Your token is " + token.getTokenNumber()
                   + ". Email notification could not be sent."
   );
  }

  return "redirect:/customer";
 }

 // ADMIN DASHBOARD

 @GetMapping("/admin")
 public String admin(Model m) {

  LocalDateTime start = LocalDate.now().atStartOfDay();
  LocalDateTime end = start.plusDays(1);

  m.addAttribute("users", users.findAll());
  m.addAttribute("services", services.findAll());

  m.addAttribute(
          "tokens",
          tokens.findByBookingTimeBetweenOrderByBookingTimeDesc(start, end)
  );

  m.addAttribute(
          "total",
          tokens.countByStatusAndBookingTimeBetween("WAITING", start, end)
                  + tokens.countByStatusAndBookingTimeBetween("CALLED", start, end)
                  + tokens.countByStatusAndBookingTimeBetween("COMPLETED", start, end)
                  + tokens.countByStatusAndBookingTimeBetween("ABSENT", start, end)
  );

  m.addAttribute(
          "waiting",
          tokens.countByStatusAndBookingTimeBetween("WAITING", start, end)
  );

  m.addAttribute(
          "completed",
          tokens.countByStatusAndBookingTimeBetween("COMPLETED", start, end)
  );

  m.addAttribute(
          "absent",
          tokens.countByStatusAndBookingTimeBetween("ABSENT", start, end)
  );

  return "admin";
 }

 // ADD BANK SERVICE

 @PostMapping("/admin/services")
 public String addService(
         @ModelAttribute com.quickq.entity.BankService s,
         RedirectAttributes ra) {

  if (services.existsByServiceCode(s.getServiceCode())) {
   ra.addFlashAttribute("error", "Service code already exists.");
   return "redirect:/admin";
  }

  s.setStatus("ACTIVE");
  services.save(s);

  ra.addFlashAttribute("success", "Service added successfully.");

  return "redirect:/admin";
 }

 // DELETE / DEACTIVATE BANK SERVICE

 @PostMapping("/admin/services/{id}/delete")
 public String deleteService(
         @PathVariable Long id,
         RedirectAttributes ra) {

  services.findById(id).ifPresent(s -> {
   s.setStatus("INACTIVE");
   services.save(s);
  });

  ra.addFlashAttribute("success", "Service deactivated successfully.");

  return "redirect:/admin";
 }

 // CREATE STAFF ACCOUNT

 @PostMapping("/admin/staff")
 public String addStaff(
         @RequestParam String name,
         @RequestParam String email,
         @RequestParam String mobile,
         @RequestParam String password,
         RedirectAttributes ra) {

  if (users.existsByEmail(email)) {
   ra.addFlashAttribute("error", "Email already exists.");
   return "redirect:/admin";
  }

  User u = new User();

  u.setName(name);
  u.setEmail(email);
  u.setMobile(mobile);

  u.setPassword(
          new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder()
                  .encode(password)
  );

  u.setRole("STAFF");

  users.save(u);

  ra.addFlashAttribute("success", "Staff account created successfully.");

  return "redirect:/admin";
 }

 // STAFF DASHBOARD

 @GetMapping("/staff")
 public String staff(Model m) {

  LocalDateTime start = LocalDate.now().atStartOfDay();
  LocalDateTime end = start.plusDays(1);

  var todayTokens =
          tokens.findByBookingTimeBetweenOrderByBookingTimeDesc(start, end);

  m.addAttribute("tokens", todayTokens);
  m.addAttribute("total", todayTokens.size());

  m.addAttribute(
          "waiting",
          todayTokens.stream()
                  .filter(t -> "WAITING".equals(t.getStatus()))
                  .count()
  );

  m.addAttribute(
          "called",
          todayTokens.stream()
                  .filter(t -> "CALLED".equals(t.getStatus()))
                  .count()
  );

  m.addAttribute(
          "completed",
          todayTokens.stream()
                  .filter(t -> "COMPLETED".equals(t.getStatus()))
                  .count()
  );

  return "staff";
 }

 // STAFF UPDATE TOKEN STATUS

 @PostMapping("/staff/{id}/status")
 public String status(
         @PathVariable Long id,
         @RequestParam String status,
         RedirectAttributes ra) {

  QueueToken token = tokens.findById(id).orElseThrow();

  if ("WAITING".equals(token.getStatus())
          && "CALLED".equals(status)) {

   queue.updateStatus(id, status);

  } else if ("CALLED".equals(token.getStatus())
          && ("COMPLETED".equals(status)
          || "ABSENT".equals(status))) {

   queue.updateStatus(id, status);

  } else {

   ra.addFlashAttribute("error", "Invalid token status change.");
   return "redirect:/staff";
  }

  ra.addFlashAttribute(
          "success",
          "Token " + token.getTokenNumber() + " updated successfully."
  );

  return "redirect:/staff";
 }

 // STAFF CALL NEXT CUSTOMER

 @PostMapping("/staff/call-next")
 public String staffCallNext(RedirectAttributes ra) {

  LocalDateTime start = LocalDate.now().atStartOfDay();
  LocalDateTime end = start.plusDays(1);

  var nextToken = tokens
          .findByBookingTimeBetweenOrderByBookingTimeDesc(start, end)
          .stream()
          .filter(t -> "WAITING".equals(t.getStatus()))
          .min(Comparator.comparing(QueueToken::getBookingTime));

  if (nextToken.isPresent()) {

   QueueToken token = nextToken.get();

   queue.updateStatus(token.getId(), "CALLED");

   ra.addFlashAttribute(
           "success",
           "Now calling customer: " + token.getTokenNumber()
   );

  } else {

   ra.addFlashAttribute(
           "error",
           "No waiting customers available."
   );
  }

  return "redirect:/staff";
 }

 // ADMIN CALL NEXT CUSTOMER

 @PostMapping("/admin/call-next")
 public String callNext(RedirectAttributes ra) {

  LocalDateTime start = LocalDate.now().atStartOfDay();
  LocalDateTime end = start.plusDays(1);

  var nextToken = tokens
          .findByBookingTimeBetweenOrderByBookingTimeDesc(start, end)
          .stream()
          .filter(t -> "WAITING".equals(t.getStatus()))
          .min(Comparator.comparing(QueueToken::getBookingTime));

  if (nextToken.isPresent()) {

   queue.updateStatus(nextToken.get().getId(), "CALLED");

   ra.addFlashAttribute(
           "success",
           "Token " + nextToken.get().getTokenNumber()
                   + " called successfully."
   );

  } else {

   ra.addFlashAttribute(
           "error",
           "No waiting tokens available."
   );
  }

  return "redirect:/admin";
 }

 // ADMIN UPDATE TOKEN STATUS

 @PostMapping("/admin/tokens/{id}/status")
 public String updateAdminTokenStatus(
         @PathVariable Long id,
         @RequestParam String status,
         RedirectAttributes ra) {

  if (!List.of("CALLED", "COMPLETED", "ABSENT").contains(status)) {

   ra.addFlashAttribute("error", "Invalid token status.");
   return "redirect:/admin";
  }

  queue.updateStatus(id, status);

  ra.addFlashAttribute(
          "success",
          "Token status updated successfully."
  );

  return "redirect:/admin";
 }

}
