package com.minsait.java.springdata.repository;

import java.util.List;

import com.minsait.java.springdata.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional(readOnly = true)
public interface CustomerRepository extends JpaRepository<Customer, Long>{

    @Query("select u from Customer u where u.customer_id = ?1")
    Customer findByCustomerId(Long customer_id);

    @Modifying
    @Query(value = "insert into Customer (customer_id,email) VALUES (:customer_id,:email)", nativeQuery = true)
    @Transactional
    void insertRow(@Param("customer_id") Long customer_id, @Param("email") String email);
}
