package com.gentech.Employee.dto;

public class EmployeeDto {
    public EmployeeDto(Integer employeeid, String employeefirstname, String employeelastname, String employeeage,
                    String employeedescription, String employeesalary, String employeelocation, String phonenumber) {
        this.employeeid = employeeid;
        this.employeefirstname = employeefirstname;
        this.employeelastname = employeelastname;
        this.employeeage = employeeage;
        this.employeedescription = employeedescription;
        this.employeesalary = employeesalary;
        this.employeelocation = employeelocation;
        this.phonenumber = phonenumber;
    }

    public Integer getEmployeeid() {

        return employeeid;
    }

    public void setEmployeeid(Integer employeeid) {

        this.employeeid = employeeid;
    }

    public String getEmployeefirstname() {

        return employeefirstname;
    }

    public void setEmployeefirstname(String employeefname) {
        this.employeefirstname = employeefname;
    }

    public String getEmployeelastname() {

        return employeelastname;
    }

    public void setEmployeelastname(String employeelname) {

        this.employeelastname = employeelname;
    }

    public String getEmployeeage() {

        return employeeage;
    }

    public void setEmployeeage(String employeeage) {

        this.employeeage = employeeage;
    }

    public String getEmployeedescription() {

        return employeedescription;
    }

    public void setEmployeedescription(String employeedescription) {

        this.employeedescription = employeedescription;
    }

    public String getEmployeesalary() {

        return employeesalary;
    }

    public void setEmployeesalary(String employeesalary) {
        this.employeesalary = employeesalary;
    }

    public String getEmployeelocation() {

        return employeelocation;
    }

    public void setEmployeelocation(String employeelocation) {

        this.employeelocation = employeelocation;
    }

    public String getPhonenumber() {

        return phonenumber;
    }

    public void setPhonenumber(String phonenumber) {

        this.phonenumber = phonenumber;
    }
    private Integer employeeid;
    private String employeefirstname;
    private String employeelastname;
    private String employeeage;
    private String employeedescription;
    private String employeesalary;
    private String employeelocation;
    private String phonenumber;
}
