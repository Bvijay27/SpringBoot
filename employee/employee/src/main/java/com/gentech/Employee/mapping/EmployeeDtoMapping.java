package com.gentech.Employee.mapping;

import com.gentech.Employee.dto.EmployeeDto;
import com.gentech.Employee.entity.Employee;

public class EmployeeDtoMapping {

    public static EmployeeDto maptoEmployeeDto(Employee employee){
        return new EmployeeDto(employee.getEmployeeid(),
                employee.getEmployeefirstname(),
                employee.getEmployeelastname(),
                employee.getEmployeeage(),
                employee.getEmployeedescription(),
                employee. getEmployeesalary(),
                employee.getEmployeelocation(),
                employee.getPhonenumber());
    }
    public static Employee maptoEmployee(EmployeeDto employeeDto){
        return new Employee(employeeDto.getEmployeeid(),
                employeeDto.getEmployeefirstname(),
                employeeDto.getEmployeelastname(),
                employeeDto.getEmployeeage(),
                employeeDto.getEmployeedescription(),
                employeeDto.getEmployeesalary(),
                employeeDto.getEmployeelocation(),
                employeeDto.getPhonenumber());
    }
}