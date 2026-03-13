package com.minsait.java.springdata.repository;

import com.minsait.java.springdata.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional(readOnly = true, isolation=Isolation.READ_COMMITTED)
public interface OrderRepository extends JpaRepository<Order, Long> {
}
