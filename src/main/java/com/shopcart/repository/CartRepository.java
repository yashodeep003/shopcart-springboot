package com.shopcart.repository;

import com.shopcart.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<CartItem, Integer> {
    List<CartItem> findByUserId(Integer userId);
    Optional<CartItem> findByUserIdAndProductId(Integer userId, Integer productId);
    void deleteByUserId(Integer userId);
    void deleteByUserIdAndProductId(Integer userId, Integer productId);

    @Query("select coalesce(sum(c.quantity), 0) from CartItem c where c.userId = :uid")
    int sumQuantityByUserId(@Param("uid") Integer uid);
}