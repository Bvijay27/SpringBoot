package com.gentech.customer.entity;

import jakarta.persistence.*;

@Entity
@Table(name="tbl_customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="cust_id")
    private Integer id;
    @Column(name="name")
    private String cutomername;
    @Column(name="p_no")
    private Double phoneNO;
    @Column(name="cust_email")
    private String email;

    public Customer() {
    }

    public Customer(Integer id, String cutomername, Double phoneNO, String email) {
        this.id = id;
        this.cutomername = cutomername;
        this.phoneNO = phoneNO;
        this.email = email;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCutomername() {
        return cutomername;
    }

    public void setCutomername(String cutomername) {
        this.cutomername = cutomername;
    }

    public Double getPhoneNO() {
        return phoneNO;
    }

    public void setPhoneNO(Double phoneNO) {
        this.phoneNO = phoneNO;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
