package com.minsait.java.service;

import com.minsait.java.entity.Customer;
import com.minsait.java.entity.Order;
import com.minsait.java.repository.CustomerJpaRepositoryImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = false)
public class CustomerService {

    private final CustomerJpaRepositoryImpl customerJpaRepositoryImpl;
    private final OrderService orderService;
    private final ProductService productService;

    public CustomerService(CustomerJpaRepositoryImpl customerJpaRepositoryImpl, OrderService orderService, ProductService productService) {
        this.customerJpaRepositoryImpl = customerJpaRepositoryImpl;
        this.orderService = orderService;
        this.productService = productService;
    }

    public List<Customer> findAllCustomer(){

        return customerJpaRepositoryImpl.findAllCustomers();
    }
    
    public Customer insert(Customer customer){

        return customerJpaRepositoryImpl.save(customer);
    }

    public Optional<Customer> deleteById(long id){
        Optional<Customer> customer = customerJpaRepositoryImpl.findById(id);
        if (customer.isPresent()){
            orderService.deleteById(id);
            productService.deleteById(id);
            customerJpaRepositoryImpl.deleteById(id);
        }
        return customer;
    }
    
}
