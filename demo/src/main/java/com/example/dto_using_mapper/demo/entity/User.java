package com.example.dto_using_mapper.demo.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="user")
public class User {
    //from user table
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    private LocalDate dateofbirth;
    private String status;


    public User(Long id, String username, String password, LocalDate dateofbirth, String status) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.dateofbirth = dateofbirth;
        this.status = status;
    }

    public User() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDate getDateofbirth() {
        return dateofbirth;
    }

    public void setDateofbirth(LocalDate dateofbirth) {
        this.dateofbirth = dateofbirth;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
