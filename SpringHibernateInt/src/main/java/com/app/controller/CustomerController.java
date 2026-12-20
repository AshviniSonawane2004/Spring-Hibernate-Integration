package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.entity.Customer;
import com.app.service.CustomerService;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/showForm")
    public String showCustomerForm(Model theModel) {
        Customer theCustomer = new Customer();
        theModel.addAttribute("theCustomer", theCustomer);
        return "customer-form";
    }

    @PostMapping("/saveCustomer")
    public String saveCustomer(@ModelAttribute("theCustomer") Customer theCustomer) {
        Customer savedCustomer = customerService.saveCustomer(theCustomer);
        if (savedCustomer == null) {
            return "redirect:/customer/showForm";
        }
        return "redirect:/customer/allCustomers";
    }

    @GetMapping("/allCustomers")
    public String getAllCustomers(Model theModel) {
        List<Customer> list = customerService.getAllCustomers();
        System.out.println(list);
        theModel.addAttribute("theCustList", list);
        return "customers-list";
    }

    @GetMapping("/updateCustomer")
    public String updateCustomer(@RequestParam("id") int id, Model theModel) {
        Customer theCustomer = customerService.getCustomerById(id);
        theModel.addAttribute("theCustomer", theCustomer);
        return "customer-form";
    }

    @GetMapping("/deleteCustomer")
    public String deleteCustomer(@RequestParam("id") int id) {
        customerService.deleteCustomerById(id);
        return "redirect:/customer/allCustomers";
    }
}