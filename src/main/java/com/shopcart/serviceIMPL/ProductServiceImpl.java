package com.shopcart.serviceIMPL;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.shopcart.entity.Product;
import com.shopcart.repository.ProductRepository;
import com.shopcart.service.ProductService;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> findAll() { return productRepository.findAll(); }

    @Override
    public Product findById(Integer id) { return productRepository.findById(id).orElse(null); }

    @Override
    public Product save(Product product) { return productRepository.save(product); }

    @Override
    public void delete(Integer id) { productRepository.deleteById(id); }

    @Override
    public long count() { return productRepository.count(); }

    @Override
    public boolean decrementStock(Integer productId, Integer qty) {
        return productRepository.decrementStock(productId, qty) > 0;
    }
}