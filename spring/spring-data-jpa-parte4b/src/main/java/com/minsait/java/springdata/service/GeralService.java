package com.minsait.java.springdata.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = false)
public class GeralService {

    private final CustomerService customerService;
    private final OrderService orderService;
    private final ProductService productService;

    public GeralService(CustomerService customerService, OrderService orderService, ProductService productService) {
        this.customerService = customerService;
        this.orderService = orderService;
        this.productService = productService;
    }
    
    @Transactional(propagation=Propagation.REQUIRED)
    public void propagationRequired(){
    	
    	customerService.findAllCustomer();
    	customerService.deleteById(100l);
    	customerService.findByCustomerId(100l);
    	
    	orderService.findAllOrders();

    	productService.findAllProducts();
    	productService.procedureAtualizaProduct(100, (float) 100.0);
    	
    }
    
    @Transactional(propagation=Propagation.REQUIRES_NEW)
    public void propagationRequiresNew(){
    	
    	customerService.findAllCustomer();
    	customerService.deleteById(100l);
    	customerService.findByCustomerId(100l);
    	
    	orderService.findAllOrders();

    	productService.findAllProducts();
    	productService.procedureAtualizaProduct(100, (float) 100.0);
    	
    }
    
    @Transactional(propagation=Propagation.MANDATORY)
    public void propagationMandatory(){
    	
    	customerService.findAllCustomer();
    	customerService.deleteById(100l);
    	customerService.findByCustomerId(100l);
    	
    	orderService.findAllOrders();

    	productService.findAllProducts();
    	productService.procedureAtualizaProduct(100, (float) 100.0);
    	
    }
    
    @Transactional(propagation=Propagation.SUPPORTS)
    public void propagationSupports(){
    	
    	customerService.findAllCustomer();
    	customerService.deleteById(100l);
    	customerService.findByCustomerId(100l);
    	
    	orderService.findAllOrders();

    	productService.findAllProducts();
    	productService.procedureAtualizaProduct(100, (float) 100.0);
    	
    }
    
    @Transactional(propagation=Propagation.NOT_SUPPORTED)
    public void propagationNotSupports(){
    	
    	customerService.findAllCustomer();
    	customerService.deleteById(100l);
    	customerService.findByCustomerId(100l);
    	
    	orderService.findAllOrders();

    	productService.findAllProducts();
    	productService.procedureAtualizaProduct(100, (float) 100.0);
    	
    }
    
    @Transactional(propagation=Propagation.NESTED)
    public void propagationNested(){
    	
    	customerService.findAllCustomer();
    	customerService.deleteById(100l);
    	customerService.findByCustomerId(100l);
    	
    	orderService.findAllOrders();

    	productService.findAllProducts();
    	productService.procedureAtualizaProduct(100, (float) 100.0);
    	
    }
    
    
}
