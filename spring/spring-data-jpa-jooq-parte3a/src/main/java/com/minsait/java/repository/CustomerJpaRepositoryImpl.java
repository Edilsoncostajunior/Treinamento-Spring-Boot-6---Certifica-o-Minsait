package com.minsait.java.repository;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.table;

import java.util.List;
import java.util.Optional;

import org.jooq.DSLContext;
import org.jooq.Record1;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.minsait.java.entity.Customer;

@Repository
public class CustomerJpaRepositoryImpl implements CustomerJpaRepository{

    private final DSLContext ctx;

    public CustomerJpaRepositoryImpl(DSLContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public List<Customer> findAllCustomers() {

        List<Customer> result = ctx.selectFrom(table("customer")).fetchInto(Customer.class);

        return result;
    }

    @Override
    public List<Customer> findAll() {

        List<Customer> result = ctx.selectFrom(table("customer")).fetchInto(Customer.class);

        return result;
    }

    @Override
    public List<Customer> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<Customer> findAll(Pageable pageable) {
        return null;
    }

    @Override
    public List<Customer> findAllById(Iterable<Long> longs) {
        return List.of();
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long aLong) {

        ctx.delete(table("customer")).where(field("customer_id").eq(aLong)).execute();

    }

    @Override
    public void delete(Customer entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends Customer> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @SuppressWarnings("unchecked")
	@Override
    public Customer save(Customer entity) {
    	
    	Record1<Object> result = ctx.insertInto(table("customer"), field("customer_id"), field("email"))
				    		       .values(entity.getCustomer_id(), entity.getEmail())
				    		       .returningResult(field("customer_id"))
				    		       .fetchOne();
    	return result != null? entity: new Customer();
    
    }

    @Override
    public <S extends Customer> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public Optional<Customer> findById(Long aLong) {
        Customer customer = ctx.selectFrom(table("customer"))
                .where(field("customer_id").eq(aLong))
                .fetchOneInto(Customer.class);
        return Optional.ofNullable(customer);
    }

    @Override
    public boolean existsById(Long aLong) {
        return false;
    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends Customer> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends Customer> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<Customer> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public Customer getOne(Long aLong) {
        return null;
    }

    @Override
    public Customer getById(Long aLong) {
        return null;
    }

    @Override
    public <S extends Customer> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends Customer> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends Customer> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends Customer> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends Customer> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends Customer> boolean exists(Example<S> example) {
        return false;
    }
}
