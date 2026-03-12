package com.klef.fsad.sdp.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="servicemanager_table")
public class ServiceManager 
{
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;
   @Column(nullable=false,length=100)
   private String companyname;
   @Column(nullable=false,length=100)
   private String companylocation;
   @Column(nullable=false,length=50)
   private String companytype;
   @Column(nullable=false,length = 50)
   private String companyemail;
   @Column(nullable=false,length=20)
   private String companycontact;
   @Column(nullable=false,length=50)
   private String managername;
   @Column(nullable=false,length=10)
   private String managergender;
   @Column(nullable=false,unique=true)
   private String manageremail;
   @Column(nullable=false,unique=true,length=20)
   private String managercontact;
   @Column(nullable=false,unique=true)
   private String username;
   @Column(nullable=false)
   private String password;
   @CreationTimestamp
   @Column(updatable=false) // Prevents updating this value later
   private LocalDateTime registeredAt;
}
