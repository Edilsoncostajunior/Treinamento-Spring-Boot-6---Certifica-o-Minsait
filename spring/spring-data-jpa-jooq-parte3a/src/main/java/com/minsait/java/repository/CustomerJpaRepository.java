package com.minsait.java.repository;

import java.util.List;

import com.minsait.java.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional(readOnly = false)
public interface CustomerJpaRepository extends JpaRepository<Customer, Long>{
    public List<Customer> findAllCustomers();
}
