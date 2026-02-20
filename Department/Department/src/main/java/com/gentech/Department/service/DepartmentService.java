package com.gentech.Department.service;

import com.gentech.Department.entity.Department;

import java.util.List;

public interface DepartmentService {
    Department createDepartment(Department department);

    List<Department> getAllDepartment();

    Department getDepartmentById(Integer id);

    Department updateDepartment(Integer id, Department department);

    void deleteDepartmentById(Integer id);
}// void because delete will not return any value.

