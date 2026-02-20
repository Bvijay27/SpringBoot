package com.gentech.employee_insurance.mapping;


import com.gentech.employee_insurance.dto.EmployeeDto;
import com.gentech.employee_insurance.entity.Employee;

public class EmployeeDtoMapping {

    public static EmployeeDto maptoEmployee(Employee employee){
        return(new EmployeeDto(employee.getEmployeeid(),employee.getEmployeename(),employee.getEmployeeage(),employee.getEmployeelocation(),employee.getPhonenumber()));
    }
    public static Employee maptoDto(EmployeeDto employee){
        return(new Employee(employee.getEmployeeid(),employee.getEmployeename(),employee.getEmployeeage(),employee.getEmployeelocation(),employee.getPhonenumber()));
    }
}
