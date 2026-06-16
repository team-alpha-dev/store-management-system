package com.storemanagement.service;

import com.storemanagement.model.Product;
import com.storemanagement.repository.ProductRepository;
import com.storemanagement.util.Validators;

import java.util.List;

public class ProductService extends AbstractService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void createProduct(Product product) {
        Validators.validateProduct(product);
        productRepository.save(product);
        notifyObservers();
    }

    public void removeProduct(String code) {
        productRepository.deleteByCode(code);
        notifyObservers();
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}
