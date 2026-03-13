package com.minsait.java.springdata.service;

import com.minsait.java.springdata.entity.Customer;
import com.minsait.java.springdata.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> findAllCustomers(){

        return customerRepository.findAll();
    }
}
