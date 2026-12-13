package com.quickq.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="queue_tokens")
public class QueueToken {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String tokenNumber;
 @ManyToOne(optional=false) @JoinColumn(name="user_id") private User user;
 @ManyToOne(optional=false) @JoinColumn(name="service_id") private BankService service;
 @Column(nullable=false) private LocalDateTime bookingTime;
 @Column(nullable=false) private String status="WAITING";
 public QueueToken(){}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getTokenNumber(){return tokenNumber;} public void setTokenNumber(String v){tokenNumber=v;}
 public User getUser(){return user;} public void setUser(User v){user=v;}
 public BankService getService(){return service;} public void setService(BankService v){service=v;}
 public LocalDateTime getBookingTime(){return bookingTime;} public void setBookingTime(LocalDateTime v){bookingTime=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
