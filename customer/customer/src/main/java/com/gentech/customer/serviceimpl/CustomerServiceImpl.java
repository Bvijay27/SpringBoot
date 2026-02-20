package com.gentech.customer.serviceimpl;

import com.gentech.customer.entity.Customer;
import com.gentech.customer.repository.CustomerRepository;
import com.gentech.customer.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CustomerServiceImpl implements CustomerService {
    private CustomerRepository repository;

    public CustomerServiceImpl(CustomerRepository repository) {
        this.repository = repository;

    }

    public Customer createCustomer(Customer customer) {
        return repository.save(customer);
    }

    @Override
    public List<Customer> getAllCustomer() {
        return repository.findAll();
    }

    @Override
    public Customer getCustomerById(Integer id) {
        Customer existingCust = repository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("The customer id " + " has not found"));
        return existingCust;
    }

    @Override
    public Customer updateCustomer(Integer id, Customer customer) {
        Customer existingCust = repository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("The customer id " + id + " has not found"));
        existingCust.setId(id);
        existingCust.setCutomername(customer.getCutomername());
        existingCust.setPhoneNO(customer.getPhoneNO());
        existingCust.setEmail(customer.getEmail());


        return repository.save(existingCust);
    }


    public void deleteCustomer(Integer id) {
        Customer existingDept = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("The Customer id" + id + "has not found"));
        repository.delete(existingDept);
    }
}
