package com.quickq.entity;
import jakarta.persistence.*;
@Entity @Table(name="services")
public class BankService {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String serviceName;
 @Column(nullable=false,unique=true) private String serviceCode;
 @Column(nullable=false) private Integer averageTime;
 @Column(length=500) private String description;
 @Column(nullable=false) private String status="ACTIVE";
 public BankService(){}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getServiceName(){return serviceName;} public void setServiceName(String v){serviceName=v;}
 public String getServiceCode(){return serviceCode;} public void setServiceCode(String v){serviceCode=v;}
 public Integer getAverageTime(){return averageTime;} public void setAverageTime(Integer v){averageTime=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
