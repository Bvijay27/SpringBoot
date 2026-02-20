package com.gentech.Employee.controller;

import com.gentech.Employee.dto.EmployeeDto;
import com.gentech.Employee.entity.Employee;
import com.gentech.Employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {
    @Autowired
    private EmployeeService service;
    //without @Autowired i,e EmployeeService is injecting into Service
    //EmployeeService Service;
    //  EmployeeController(EmployeeService service){
    //  this.Service=service;

    // ================= CREATE =================

//    http://localhost:8083/api/v1/Createemployee
    @PostMapping("/Createemployee")
    public ResponseEntity<String> createEmployee(@RequestBody Employee employee) {
        String result = service.createEmployee(employee);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    // ================= READ =================

//    http://localhost:8083/api/v1/Getemployee
    @GetMapping("/Getemployee")
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {

        return ResponseEntity.ok(service.getAllEmployees());
    }

//    http://localhost:8083/api/v1/firstname/Sophia
    @GetMapping("/firstname/{fname}")
    public ResponseEntity<List<EmployeeDto>> findByFirstName(@PathVariable("fname") String empfname) {
        return ResponseEntity.ok(service.findByFirstName(empfname));
    }

//http://localhost:8083/api/v1/firstname/Sophia
    @GetMapping("/lastname/{lname}")
    public ResponseEntity<List<EmployeeDto>> findByLastName(@PathVariable String lname) {
        return ResponseEntity.ok(service.findByLastName(lname));
    }

    @GetMapping("empage/{age}")
    public ResponseEntity<List<EmployeeDto>> findByAge(@RequestParam String empage) {
        return ResponseEntity.ok(service.findByAge(empage));
    }

    @GetMapping("empdesc/{description}")
    public ResponseEntity<List<EmployeeDto>> findByDescriptionLike(@RequestParam String empdesc) {
        return ResponseEntity.ok(service.findByDescriptionLike(empdesc));
    }

    @GetMapping("/created-after")
    public ResponseEntity<List<EmployeeDto  >> getCreatedAfter(@RequestParam Date date) {
        return ResponseEntity.ok(service.getCreatedAfter(date));
    }

    // ================= UPDATE =================

    @PutMapping("/location/{id}")
    public ResponseEntity<String> updateEmployeeLocation(
            @PathVariable Integer id,
            @RequestParam String location) {
        return ResponseEntity.ok(service.updateEmployeeLocation(id, location));
    }

    @PutMapping("fname-age/{id}/")
    public ResponseEntity<String> updateFirstnameANDAge(
            @PathVariable Integer id,
            @RequestParam String empfname,
            @RequestParam String empage) {
        return ResponseEntity.ok(service.updateFirstnameANDAge(id, empfname, empage));
    }
    // ================= DELETE =================

    @DeleteMapping("/delete")
    public ResponseEntity<String>deleteByLocation(@RequestParam String emplocation) {
        return  ResponseEntity.ok(service.deleteByLocation(emplocation));
    }

    // ================= COUNT =================

     //    http://localhost:8083/api/v1/count?empdesc=Data Analyst
    @GetMapping("/count")
    public ResponseEntity<Long> countByDescription(@RequestParam  String empdesc) {
        return ResponseEntity.ok(service.countByDescription(empdesc));
    }
}





