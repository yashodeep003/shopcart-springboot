package com.shopcart.repository;

import com.shopcart.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Integer> {

    // --- Customer order history (lazy items — kept for backwards compat) ---
    List<Order> findByUserIdOrderByOrderIdDesc(Integer userId);

    // --- Admin list (without items — used by other code paths) ---
    List<Order> findAllByOrderByOrderIdDesc();

    // --- Dashboard recent orders ---
    List<Order> findTop10ByOrderByOrderIdDesc();

    // --- ★ NEW: Admin orders list with items eagerly fetched ---
    @Query("select distinct o from Order o left join fetch o.items order by o.orderId desc")
    List<Order> findAllWithItems();

    // --- Customer order history with items ---
    @Query("select distinct o from Order o left join fetch o.items where o.userId = :uid order by o.orderId desc")
    List<Order> findByUserIdWithItems(@Param("uid") Integer uid);

    // --- Single order with items (for detail pages) ---
    @Query("select distinct o from Order o left join fetch o.items where o.orderId = :id")
    Optional<Order> findByIdWithItems(@Param("id") Integer id);

    // --- Dashboard revenue stat ---
    @Query("select coalesce(sum(o.totalAmount), 0) from Order o where o.paymentStatus = 'COMPLETED'")
    BigDecimal totalRevenue();
}