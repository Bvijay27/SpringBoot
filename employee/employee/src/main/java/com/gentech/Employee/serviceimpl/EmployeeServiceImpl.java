package com.gentech.Employee.serviceimpl;

import com.gentech.Employee.dto.EmployeeDto;
import com.gentech.Employee.entity.Employee;
import com.gentech.Employee.mapping.EmployeeDtoMapping;
import com.gentech.Employee.repository.EmployeeRepository;
import com.gentech.Employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository repository;


    // CREATE (Native Insert)
    @Override
    public String createEmployee(Employee employee) {
        int rows = repository.insertEmployee(
                employee.getEmployeefirstname(),
                employee.getEmployeelastname(),
                employee.getEmployeeage(),
                employee.getEmployeedescription(),
                employee.getEmployeesalary(),
                employee.getEmployeelocation(),
                employee.getPhonenumber()
        );
        return rows > 0 ? "Employee inserted successfully" : "Employee insert failed";
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        return repository.getAllEmployees().stream().map((Employee)->
                EmployeeDtoMapping.maptoEmployeeDto(Employee)).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDto> findByFirstName(String empfname) {
        return repository.findByEmpFirstName(empfname).stream().map((Employee)->
                EmployeeDtoMapping.maptoEmployeeDto(Employee)).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDto> findByLastName(String emplname) {
        return repository.findByLastName(emplname).stream().map((Employee)->
                EmployeeDtoMapping.maptoEmployeeDto(Employee)).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDto> findByAge(String empage) {
        return repository.findByAge(empage).stream().map((Employee)->
                EmployeeDtoMapping.maptoEmployeeDto(Employee)).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDto> findByDescriptionLike(String empdesc) {
        return repository.findByDescriptionLike(empdesc).stream().map((Employee)->
                EmployeeDtoMapping.maptoEmployeeDto(Employee)).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDto> getCreatedAfter(Date date) {
        return repository.findCreatedAfter(date).stream().map((Employee)->
                EmployeeDtoMapping.maptoEmployeeDto(Employee)).collect(Collectors.toList());
    }

 // JpQl Method:
    @Override
    public String updateEmployeeLocation(Integer id, String emplocation) {
        int rows = repository.updateEmployeeLocation(emplocation, id);
        return rows > 0 ? "Address updated successfully" : "Employee not found";
    }

    @Override
    public String updateFirstnameANDAge(Integer id, String empfname, String empage) {
        int rows = repository.updateFirstnameANDAge(empfname, empage, id);
        return rows > 0 ? "Name and Gender updated" : "Employee not found";
    }

    @Override
    public String deleteByLocation(String emplocation) {
        repository.deleteByLocation(emplocation);
        return "Employee deleted successfully";
    }

    @Override
    public Long countByDescription(String empdesc) {
        return repository.countByDescription(empdesc);
    }
}
