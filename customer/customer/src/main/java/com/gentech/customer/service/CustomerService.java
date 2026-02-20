package com.gentech.customer.service;

import com.gentech.customer.entity.Customer;

import java.util.List;
  //Customer=class and customer=object
public interface CustomerService {
    Customer createCustomer(Customer customer);
    List<Customer> getAllCustomer();
    Customer getCustomerById(Integer id);
    Customer updateCustomer(Integer id, Customer customer);
    void deleteCustomer (Integer id);
}
