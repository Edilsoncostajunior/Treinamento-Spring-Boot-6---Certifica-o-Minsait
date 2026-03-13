package com.minsait.java.service;

import com.minsait.java.entity.Order;
import com.minsait.java.entity.Product;
import com.minsait.java.repository.ProductJpaRepositoryImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = false)
public class ProductService {

    private final ProductJpaRepositoryImpl productJpaRepositoryImpl;

    public ProductService(ProductJpaRepositoryImpl productJpaRepositoryImpl) {
        this.productJpaRepositoryImpl = productJpaRepositoryImpl;
    }

    public List<Product> findAllProducts(){
        return productJpaRepositoryImpl.findAllProducts();
    }
    
    public Product insert(Product product){
        return productJpaRepositoryImpl.save(product);
    }
    public void deleteById(Long id) {
        productJpaRepositoryImpl.deleteById(id);
    }

}
