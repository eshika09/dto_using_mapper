package com.example.dto_using_mapper.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Entity
@Table(name = "contact")
@Setter
public class Contact {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="user_id")
    private Long userId;

    @Column(name = "mobile_number")
    private String mobileNumber;

    @Column(name = "email_id")
    private String email;

    public Contact(Long userId, String mobileNumber, String email) {
        this.userId = userId;
        this.mobileNumber = mobileNumber;
        this.email = email;
    }
    public Contact(){}

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
