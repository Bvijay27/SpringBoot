package com.gentech.Department.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

// tomcat disabled @ pom.xml
@Entity
@Table(name="Department") //To change table name from Department to DepartmentInfo (optional)
public class Department {  //bean class
    @Id //To make it primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // TO provide unique autoincrement id
    private Integer deptid;
    @Column(name = "deptnames")//To change column name
    private String deptname;
    @Column(name = "loc")
    private String location;
    @Column(name = "Mobileno")
    private String mobno;
    @CreationTimestamp
    @Column(name = "created_at")

    private Date createdAT;
    @UpdateTimestamp
    @Column(name = "updated_at")
    private Date updatedAt;

    public Department() {
    }

    public Department(Integer deptid, String deptname, String location, String mobno, Date createdAT, Date updatedAt) {
        this.deptid = deptid;
        this.deptname = deptname;
        this.location = location;
        this.mobno = mobno;
        this.createdAT = createdAT;
        this.updatedAt = updatedAt;
    }

    public Integer getDeptid() {
        return deptid;
    }

    public void setDeptid(Integer deptid) {
        this.deptid = deptid;
    }

    public String getDeptname() {
        return deptname;
    }

    public void setDeptname(String deptname) {
        this.deptname = deptname;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getMobno() {
        return mobno;
    }

    public void setMobno(String mobno) {
        this.mobno = mobno;
    }

    public Date getCreatedAT() {
        return createdAT;
    }

    public void setCreatedAT(Date createdAT) {
        this.createdAT = createdAT;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }
}

