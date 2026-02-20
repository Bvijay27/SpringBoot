package com.gentech.employee_insurance.repository;
import com.gentech.employee_insurance.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
}

