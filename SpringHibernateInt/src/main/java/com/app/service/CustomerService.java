package com.app.service;

import java.util.List;

import com.app.entity.Customer;

public interface CustomerService {

    Customer saveCustomer(Customer theCustomer);

    List<Customer> getAllCustomers();

    Customer getCustomerById(int theId);

    void deleteCustomerById(int theId);
}