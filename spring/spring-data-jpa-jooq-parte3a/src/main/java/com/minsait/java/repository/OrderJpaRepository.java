package com.minsait.java.repository;

import com.minsait.java.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional(readOnly = false)
public interface OrderJpaRepository extends JpaRepository<Order, Long> {
    public List<Order> findAllOrders();
}
