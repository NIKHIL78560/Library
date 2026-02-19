package com.library;

import java.time.LocalDate;

/**
 * Member class represents a library member
 */
public class Member {
    private int memberId;
    private String memberName;
    private String email;
    private String phoneNumber;
    private String address;
    private LocalDate registrationDate;
    private LocalDate expiryDate;
    private boolean active;
    
    // Default Constructor
    public Member() {
    }
    
    // Parameterized Constructor
    public Member(int memberId, String memberName, String email, String phoneNumber, String address, 
                  LocalDate registrationDate, LocalDate expiryDate, boolean active) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.registrationDate = registrationDate;
        this.expiryDate = expiryDate;
        this.active = active;
    }
    
    // Constructor without memberId (for new members)
    public Member(String memberName, String email, String phoneNumber, String address, 
                  LocalDate registrationDate, LocalDate expiryDate) {
        this.memberName = memberName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.registrationDate = registrationDate;
        this.expiryDate = expiryDate;
        this.active = true;
    }
    
    // Getters and Setters
    public int getMemberId() {
        return memberId;
    }
    
    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }
    
    public String getMemberName() {
        return memberName;
    }
    
    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }
    
    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }
    
    public LocalDate getExpiryDate() {
        return expiryDate;
    }
    
    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    public boolean isActive() {
        return active;
    }
    
    public void setActive(boolean active) {
        this.active = active;
    }
    
    @Override
    public String toString() {
        return "Member{" +
                "memberId=" + memberId +
                ", memberName='" + memberName + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", address='" + address + '\'' +
                ", registrationDate=" + registrationDate +
                ", expiryDate=" + expiryDate +
                ", active=" + active +
                '}';
    }
}
