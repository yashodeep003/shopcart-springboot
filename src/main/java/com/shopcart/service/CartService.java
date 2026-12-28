package com.shopcart.service;

import com.shopcart.entity.CartItem;
import java.util.List;

public interface CartService {
	List<CartItem> getCartForUser(Integer userId);

	void addToCart(Integer userId, Integer productId, Integer quantity);

	void updateQuantity(Integer userId, Integer productId, Integer quantity);

	void removeFromCart(Integer userId, Integer productId);

	void clearCart(Integer userId);

	int getCartCount(Integer userId);
}