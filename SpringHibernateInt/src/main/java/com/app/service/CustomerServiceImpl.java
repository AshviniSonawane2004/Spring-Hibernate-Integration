package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.dao.CustomerDAO;
import com.app.entity.Customer;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerDAO customerDAO;

    @Override
    @Transactional
    public Customer saveCustomer(Customer theCustomer) {
        return customerDAO.saveCustomer(theCustomer);
    }

    @Override
    @Transactional
    public List<Customer> getAllCustomers() {
        return customerDAO.getAllCustomers();
    }

    @Override
    @Transactional
    public Customer getCustomerById(int theId) {
        return customerDAO.getCustomerById(theId);
    }

    @Override
    @Transactional
    public void deleteCustomerById(int theId) {
        customerDAO.deleteCustomerById(theId);
    }
}