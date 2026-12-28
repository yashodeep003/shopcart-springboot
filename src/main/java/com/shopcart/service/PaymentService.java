package com.shopcart.service;

import com.shopcart.entity.Order;
import com.shopcart.dto.CheckoutForm;

public interface PaymentService {
	Order placeOrder(Integer userId, String username, CheckoutForm shipping, String paymentMethod);
}