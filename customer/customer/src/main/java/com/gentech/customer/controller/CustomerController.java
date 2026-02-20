package com.gentech.customer.controller;

import com.gentech.customer.entity.Customer;
import com.gentech.customer.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v2")

public class CustomerController {
    private CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }
    @PostMapping("/customers")

    public ResponseEntity<Customer> saveCustomer(@RequestBody Customer customer) {
        return new ResponseEntity<>(service.createCustomer(customer), HttpStatus.CREATED);
    }
    @GetMapping("/customers")

    public ResponseEntity<List<Customer>> getCustomers() {
        return new ResponseEntity<>(service.getAllCustomer(), HttpStatus.OK);

    }

    @GetMapping("/customers/{id}")
    public ResponseEntity<Customer> getCustomer(@PathVariable Integer id) {
        return new ResponseEntity<>(service.getCustomerById(id), HttpStatus.OK);
    }
    @PutMapping("/customers/{id}")
    public ResponseEntity<Customer> editCustomer(
            @PathVariable Integer id,
            @RequestBody Customer customer) {

        return new ResponseEntity<>(service.updateCustomer(id, customer), HttpStatus.OK);
    }
    @DeleteMapping("/customers/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Integer id) {
        service.deleteCustomer(id);
        return new ResponseEntity<>("The customer with id " + id + " deleted successfully", HttpStatus.OK);
    }

}