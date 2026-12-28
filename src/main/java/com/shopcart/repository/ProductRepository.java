package com.shopcart.repository;

import com.shopcart.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    @Modifying
    @Query("update Product p set p.pQuantity = p.pQuantity - :qty where p.pId = :id and p.pQuantity >= :qty")
    int decrementStock(@Param("id") Integer id, @Param("qty") Integer qty);
}