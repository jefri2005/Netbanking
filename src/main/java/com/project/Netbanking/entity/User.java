package com.project.Netbanking.entity;
public class User {
    private int customerid;
    private String fullname;
    private String email;
    private String phonenumber;
    private String username;
    private String password;
    private String address;
    public User() {
    }
    public User(String fullname, String email, String phonenumber,String username,String password, String address) {
        this.fullname = fullname;
        this.email = email;
        this.phonenumber = phonenumber;
        this.username=username;
        this.password=password;
        this.address = address;
    }

    public int getCustomerid() {
        return customerid;
    }
    public void setCustomerid(int customerid) {
        this.customerid = customerid;
    }
    public String getFullname() {
        return fullname;
    }
    public void setFullname(String fullname) {
        this.fullname = fullname;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhonenumber() {
        return phonenumber;
    }
    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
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
    	this.password=password;
    }
    
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
}