package com.shopcart.service;

import com.shopcart.entity.Product;
import java.util.List;

public interface ProductService {
	List<Product> findAll();

	Product findById(Integer id);

	Product save(Product product);

	void delete(Integer id);

	long count();

	boolean decrementStock(Integer productId, Integer qty);
}