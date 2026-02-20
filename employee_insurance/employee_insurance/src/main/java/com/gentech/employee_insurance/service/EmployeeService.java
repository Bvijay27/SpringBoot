package com.gentech.employee_insurance.service;
import com.gentech.employee_insurance.dto.EmployeeDto;
import com.gentech.employee_insurance.entity.Employee;

import java.util.List;

public interface EmployeeService {

    public EmployeeDto createemployee(Employee employee );
    public EmployeeDto updateemployee(Employee employee,Integer id);
    public List<EmployeeDto> getallemployees();
    public EmployeeDto getemployeebyid(Integer id);
    public void deleteemployee(Integer id);
}

