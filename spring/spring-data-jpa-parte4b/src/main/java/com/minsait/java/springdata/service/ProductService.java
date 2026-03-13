package com.minsait.java.springdata.service;

import com.minsait.java.springdata.entity.Product;
import com.minsait.java.springdata.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = false)
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    @Transactional(propagation=Propagation.REQUIRES_NEW)
    public List<Product> findAllProducts(){

        return productRepository.findAll();
    }
    
    @Transactional(propagation=Propagation.SUPPORTS)
    public Float procedureAtualizaProduct(Integer id, Float preco){
        return productRepository.procedureAtualizaProduct(id,preco);
    }
}
