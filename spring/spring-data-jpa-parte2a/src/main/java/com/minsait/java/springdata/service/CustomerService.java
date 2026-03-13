package com.minsait.java.springdata.service;

import com.minsait.java.springdata.entity.Customer;
import com.minsait.java.springdata.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = false)
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> findAllCustomer(){

        return customerRepository.findAll();
    }

    public Customer save(Customer customer){
        return customerRepository.save(customer);
    }

    public void insert(Customer customer){
        customerRepository.insertRow(customer.getCustomer_id(),customer.getEmail());
    }

    public Customer findByCustomerId(Long customerId){
        return customerRepository.findByCustomerId(customerId);
    }
}
