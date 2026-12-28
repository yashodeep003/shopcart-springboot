package com.shopcart.serviceIMPL;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.shopcart.dto.CheckoutForm;
import com.shopcart.entity.CartItem;
import com.shopcart.entity.Order;
import com.shopcart.entity.OrderItem;
import com.shopcart.repository.CartRepository;
import com.shopcart.repository.OrderRepository;
import com.shopcart.repository.ProductRepository;
import com.shopcart.service.PaymentService;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public PaymentServiceImpl(OrderRepository orderRepository,
                              CartRepository cartRepository,
                              ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    @Override
    public Order placeOrder(Integer userId, String username,
                            CheckoutForm shipping, String paymentMethod) {
        List<CartItem> cart = cartRepository.findByUserId(userId);
        if (cart.isEmpty()) throw new IllegalStateException("Cart is empty");

        BigDecimal subtotal = cart.stream()
                .map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal shippingCharge = subtotal.compareTo(new BigDecimal("500")) >= 0
                ? BigDecimal.ZERO : new BigDecimal("50");
        BigDecimal tax = subtotal.multiply(new BigDecimal("0.05"));
        BigDecimal total = subtotal.add(shippingCharge).add(tax);

        Order order = new Order();
        order.setUserId(userId);
        order.setUserName(username);
        order.setOrderDate(LocalDateTime.now().toString());
        order.setTotalAmount(total);
        order.setPaymentMethod(paymentMethod);
        order.setPaymentStatus("COMPLETED");
        order.setOrderStatus("PROCESSING");
        order.setShippingAddress(shipping.getFullAddress());
        order.setPhone(shipping.getPhone());

        for (CartItem c : cart) {
            OrderItem oi = new OrderItem();
            oi.setProductId(c.getProductId());
            oi.setProductName(c.getProduct().getPName());
            oi.setQuantity(c.getQuantity());
            oi.setPrice(c.getProduct().getPPrice());
            order.addItem(oi);

            productRepository.decrementStock(c.getProductId(), c.getQuantity());
        }

        Order saved = orderRepository.save(order);
        cartRepository.deleteByUserId(userId);
        return saved;
    }
}