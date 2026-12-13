package com.quickq.config;
import com.quickq.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean SecurityFilterChain filterChain(HttpSecurity http, CustomUserDetailsService uds) throws Exception {
  http.userDetailsService(uds)
   .authorizeHttpRequests(a -> a.requestMatchers("/","/register","/css/**","/js/**","/images/**").permitAll()
    .requestMatchers("/admin/**").hasRole("ADMIN")
    .requestMatchers("/staff/**").hasAnyRole("STAFF","ADMIN")
    .requestMatchers("/customer/**").hasRole("CUSTOMER")
    .anyRequest().authenticated())
   .formLogin(f -> f.loginPage("/login").successHandler((request,response,authentication)->{
     boolean admin=authentication.getAuthorities().stream().anyMatch(x->x.getAuthority().equals("ROLE_ADMIN"));
     boolean staff=authentication.getAuthorities().stream().anyMatch(x->x.getAuthority().equals("ROLE_STAFF"));
     response.sendRedirect(admin?"/admin":staff?"/staff":"/customer");
   }).permitAll())
   .logout(l -> l.logoutSuccessUrl("/").permitAll());
  return http.build();
 }
}
