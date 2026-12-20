package com.app.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.app.entity.Customer;

@Repository
public class CustomerDAOImpl implements CustomerDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public Customer saveCustomer(Customer theCustomer) {
        Session session = sessionFactory.getCurrentSession();
        return session.merge(theCustomer);
    }

    @Override
    public List<Customer> getAllCustomers() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Customer", Customer.class).getResultList();
    }

    @Override
    public Customer getCustomerById(int theId) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Customer.class, theId);
    }

    @Override
    public void deleteCustomerById(int theId) {
        Session session = sessionFactory.getCurrentSession();
        Customer customer = session.byId(Customer.class).load(theId);
        if (customer != null) {
            session.remove(customer);
        }
    }
}