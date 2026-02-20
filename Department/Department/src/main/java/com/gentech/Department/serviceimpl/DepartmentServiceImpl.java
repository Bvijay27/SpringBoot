package com.gentech.Department.serviceimpl;

import com.gentech.Department.entity.Department;
import com.gentech.Department.exception.ResourceNotFoundException;
import com.gentech.Department.repository.DepartmentRepository;
import com.gentech.Department.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class DepartmentServiceImpl implements DepartmentService {
    private DepartmentRepository repository;
    public DepartmentServiceImpl(DepartmentRepository repository){

        this.repository=repository;
    }

    @Override
    public Department createDepartment(Department department) {

        return repository.save(department);
    }

    @Override
    public List<Department> getAllDepartment() {

        return repository.findAll();
    }

    @Override
    public Department getDepartmentById(Integer id) {
        Department existingDept=repository.findById(id).orElseThrow(() ->
                //  () ->  lambda expression
                new ResourceNotFoundException("The Department id "+id+" has not found"));
        return existingDept;
    }

    @Override
    public Department updateDepartment(Integer id, Department department) {
        Department existingDept=repository.findById(id).orElseThrow(
                ()-> //lamda expression to used point the action
                 new ResourceNotFoundException("The Department id "+id+" has not found"));
        existingDept.setDeptid(id);
        existingDept.setDeptname(department.getDeptname());
        existingDept.setLocation(department.getLocation());
        return repository.save(existingDept);
    }

    @Override
    public void deleteDepartmentById(Integer id) {
        Department existingDept=repository.findById(id).orElseThrow(
                () ->
                 new ResourceNotFoundException("The Department id "+id+"has not found"));
        repository.delete(existingDept);

    }
}
