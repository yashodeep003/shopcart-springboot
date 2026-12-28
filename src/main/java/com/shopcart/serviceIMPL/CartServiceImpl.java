package com.shopcart.serviceIMPL;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.shopcart.entity.CartItem;
import com.shopcart.repository.CartRepository;
import com.shopcart.service.CartService;

@Service
@Transactional
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    public CartServiceImpl(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    public List<CartItem> getCartForUser(Integer userId) {
        return cartRepository.findByUserId(userId);
    }

    @Override
    public void addToCart(Integer userId, Integer productId, Integer quantity) {
        CartItem item = cartRepository.findByUserIdAndProductId(userId, productId)
                .orElseGet(() -> {
                    CartItem c = new CartItem();
                    c.setUserId(userId);
                    c.setProductId(productId);
                    c.setQuantity(0);
                    return c;
                });
        item.setQuantity(item.getQuantity() + quantity);
        cartRepository.save(item);
    }

    @Override
    public void updateQuantity(Integer userId, Integer productId, Integer quantity) {
        if (quantity <= 0) {
            cartRepository.deleteByUserIdAndProductId(userId, productId);
            return;
        }
        cartRepository.findByUserIdAndProductId(userId, productId).ifPresent(c -> {
            c.setQuantity(quantity);
            cartRepository.save(c);
        });
    }

    @Override
    public void removeFromCart(Integer userId, Integer productId) {
        cartRepository.deleteByUserIdAndProductId(userId, productId);
    }

    @Override
    public void clearCart(Integer userId) {
        cartRepository.deleteByUserId(userId);
    }

    @Override
    public int getCartCount(Integer userId) {
        return cartRepository.sumQuantityByUserId(userId);
    }
}