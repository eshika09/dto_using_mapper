package com.example.dto_using_mapper.demo.entity;

public class UserResponse {
    private Long id;
    private String name;
    private String password;
    private String dob;
    private String status;

    public UserResponse(Long id, String name, String password, String dob, String status) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.dob = dob;
        this.status = status;
    }
    public UserResponse() {
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    //from contact table
    private String mob;
    private String emailId;

    public UserResponse(String mob, String emailId) {
        this.mob = mob;
        this.emailId = emailId;
    }

    public String getMob() {
        return mob;
    }

    public void setMob(String mob) {
        this.mob = mob;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }
}
