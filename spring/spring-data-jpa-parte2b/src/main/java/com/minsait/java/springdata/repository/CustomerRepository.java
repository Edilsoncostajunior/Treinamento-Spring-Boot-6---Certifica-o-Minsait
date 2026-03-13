package com.minsait.java.springdata.repository;

import java.util.List;

import com.minsait.java.springdata.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.LockModeType;

@Repository
@Transactional(isolation=Isolation.READ_UNCOMMITTED)
public interface CustomerRepository extends JpaRepository<Customer, Long>{

    @Lock(LockModeType.OPTIMISTIC)
    @Query("select u from Customer u where u.customer_id = ?1")
    Customer findByCustomerId(Long customer_id);

    @Modifying
    @Query("delete from Customer u where u.customer_id = ?1")
    void deleteByCustomerId(Long customer_id);
}
