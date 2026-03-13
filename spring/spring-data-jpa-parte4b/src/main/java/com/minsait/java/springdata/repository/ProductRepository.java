package com.minsait.java.springdata.repository;

import com.minsait.java.springdata.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@Repository
@Transactional(readOnly = true, isolation=Isolation.REPEATABLE_READ)
public interface ProductRepository extends JpaRepository<Product, Long> {
    @Procedure(name = "Product.procedure_sp_atualiza")
    Float procedureAtualizaProduct(@Param("id") Integer id, @Param("preco") Float preco);
}
