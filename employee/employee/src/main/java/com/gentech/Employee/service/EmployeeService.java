package com.gentech.Employee.service;

import com.gentech.Employee.dto.EmployeeDto;
import com.gentech.Employee.entity.Employee;

import java.util.Date;
import java.util.List;

public interface EmployeeService {

    // CREATE
    String createEmployee(Employee employee);

    // READ
    List<EmployeeDto> getAllEmployees();
    List<EmployeeDto> findByFirstName(String empfname);
    List<EmployeeDto> findByLastName(String emplname);
    List<EmployeeDto> findByAge(String empage);
    List<EmployeeDto> findByDescriptionLike(String empdesc);
    List<EmployeeDto> getCreatedAfter(Date date);

    // UPDATE
    String updateEmployeeLocation(Integer id, String location);
    String updateFirstnameANDAge(Integer id, String empfname, String empage);


    // DELETE
    String deleteByLocation(String emplocation);

    // COUNT
    Long countByDescription(String empdesc);

}
