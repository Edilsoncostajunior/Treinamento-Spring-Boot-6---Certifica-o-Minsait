package com.minsait.java.springdata.service;

import com.minsait.java.springdata.entity.Customer;
import com.minsait.java.springdata.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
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
    
    @Transactional(propagation=Propagation.REQUIRES_NEW)
    public List<Customer> findAllCustomer(){

        return customerRepository.findAll();
    }
    
    @Transactional(propagation=Propagation.MANDATORY)
    public void deleteById(Long id){
        customerRepository.deleteByCustomerId(id);
    }
    
    @Transactional(propagation=Propagation.NEVER)
    public Customer findByCustomerId(Long customerId){
        return customerRepository.findByCustomerId(customerId);
    }
}
