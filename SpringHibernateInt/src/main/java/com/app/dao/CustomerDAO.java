package com.app.dao;

import java.util.List;

import com.app.entity.Customer;

public interface CustomerDAO {

    Customer saveCustomer(Customer theCustomer);

    List<Customer> getAllCustomers();

    Customer getCustomerById(int theId);

    void deleteCustomerById(int theId);
}