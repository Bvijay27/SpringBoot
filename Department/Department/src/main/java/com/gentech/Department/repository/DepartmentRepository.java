package com.gentech.Department.repository;

import com.gentech.Department.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
//it is interface
public interface DepartmentRepository extends JpaRepository<Department, Integer> {
}
