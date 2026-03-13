package com.minsait.java.repository;

import com.minsait.java.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional(readOnly = false)
public interface ProductJpaRepository extends JpaRepository<Product, Long> {
    public List<Product> findAllProducts();
}
