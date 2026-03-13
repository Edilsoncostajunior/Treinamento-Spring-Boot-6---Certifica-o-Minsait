package com.minsait.java.springdata.repository;

import com.minsait.java.springdata.entity.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional(readOnly = true)
public interface CustomerRepository extends MongoRepository<Customer, String> {
}
