package com.quickq.service;
import com.quickq.entity.*;
import com.quickq.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.List;
@Service
public class QueueService {
 private final QueueTokenRepository tokens; private final BankServiceRepository services;
 public QueueService(QueueTokenRepository t,BankServiceRepository s){tokens=t;services=s;}
 @Transactional public QueueToken book(User user,Long serviceId){
  BankService service=services.findById(serviceId).orElseThrow();
  if(!"ACTIVE".equals(service.getStatus())) throw new IllegalArgumentException("Service is inactive");
  String date=LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
  long sequence=tokens.count()+1;
  QueueToken token=new QueueToken(); token.setUser(user); token.setService(service);
  token.setBookingTime(LocalDateTime.now()); token.setStatus("WAITING");
  token.setTokenNumber(service.getServiceCode()+"-"+date+"-"+String.format("%03d",sequence));
  return tokens.save(token);
 }
 public long position(QueueToken token){
  return tokens.countAhead(token.getService().getId(),token.getBookingTime())+1;
 }
 public long waitingMinutes(QueueToken token){
  return Math.max(0,position(token)-1)*token.getService().getAverageTime();
 }
 public List<QueueToken> queueFor(Long serviceId){
  return tokens.findByServiceIdAndStatusOrderByBookingTimeAsc(serviceId,"WAITING");
 }
 public List<QueueToken> all(){return tokens.findAll();}
 public List<BankService> activeServices(){return services.findByStatus("ACTIVE");}
 public void updateStatus(Long id,String status){
  QueueToken t=tokens.findById(id).orElseThrow(); t.setStatus(status); tokens.save(t);
 }
}
