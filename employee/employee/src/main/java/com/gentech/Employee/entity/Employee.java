package com.gentech.Employee.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Entity  //Its Bean class
@Table(name="tbl_employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "empid")
    private Integer employeeid;

    @Column(name = "empfname")
    private String employeefirstname;

    @Column(name = "emplname")
    private String employeelastname;

    @Column(name = "empage")
    private String employeeage;

    @Column(name = "empdesc")
    private String employeedescription;

    @Column(name = "empsal")
    private String employeesalary;

    @Column(name = "emplocation")
    private String employeelocation;

    @Column(name = "phoneno")
    private String phonenumber;

    @CreationTimestamp
    @Column(name = "created_at")
    private Date createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Date updatedAt;

    public Employee() {
    }

    public Employee(Integer employeeid, String employeefirstname, String employeelastname, String employeeage, String employeedescription, String employeesalary, String employeelocation, String phonenumber) {
        this.employeeid = employeeid;
        this.employeefirstname = employeefirstname;
        this.employeelastname = employeelastname;
        this.employeeage = employeeage;
        this.employeedescription = employeedescription;
        this.employeesalary = employeesalary;
        this.employeelocation = employeelocation;
        this.phonenumber = phonenumber;
    }

    // Getters and Setters
    public Integer getEmployeeid() { return employeeid; }
    public void setEmployeeid(Integer employeeid) { this.employeeid = employeeid; }

    public String getEmployeefirstname() { return employeefirstname; }
    public void setEmployeefirstname(String employeefirstname) { this.employeefirstname = employeefirstname; }

    public String getEmployeelastname() { return employeelastname; }
    public void setEmployeelastname(String employeelastname) { this.employeelastname = employeelastname; }

    public String getEmployeeage() { return employeeage; }
    public void setEmployeeage(String employeeage) { this.employeeage = employeeage; }

    public String getEmployeedescription() { return employeedescription; }
    public void setEmployeedescription(String employeedescription) { this.employeedescription = employeedescription; }

    public String getEmployeesalary() { return employeesalary; }
    public void setEmployeesalary(String employeesalary) { this.employeesalary = employeesalary; }

    public String getEmployeelocation() { return employeelocation; }
    public void setEmployeelocation(String employeelocation) { this.employeelocation = employeelocation; }

    public String getPhonenumber() { return phonenumber; }
    public void setPhonenumber(String phonenumber) { this.phonenumber = phonenumber; }

    public Date getCreatedAt() { return createdAt; }
    public Date getUpdatedAt() { return updatedAt; }
}
