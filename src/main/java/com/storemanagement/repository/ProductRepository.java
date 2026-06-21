package com.storemanagement.repository;

import com.storemanagement.model.Product;
import com.storemanagement.util.FileUtils;

import java.util.List;
import java.util.Optional;

public class ProductRepository {
    private static final String FILE_PATH = "data/products.json";

    public List<Product> findAll() {
        return FileUtils.readListFromFile(FILE_PATH, Product.class);
    }

    public void save(Product product) {
        List<Product> products = findAll();

        boolean exists = products.stream()
                .anyMatch(p -> p.getCode().equals(product.getCode()));

        if (!exists) {
            products.add(product);
            FileUtils.writeToFile(FILE_PATH, products);
        }
    }

    public Optional<Product> findByCode(String code) {
        return findAll()
                .stream()
                .filter(product -> product.getCode().equals(code))
                .findFirst();
    }


    public List<Product> findAllByName(String name) {
        return findAll()
                .stream()
                .filter(product -> product.getName().equals(name))
                .toList();
    }

    public void deleteByCode(String code) {
        List<Product> products = findAll();
        products.removeIf(p -> p.getCode().equals(code));
        FileUtils.writeToFile(FILE_PATH, products);
    }

    public boolean update(Product updatedProduct) {
        List<Product> products = findAll();
        Optional<Product> existingProduct = products.stream()
                .filter(p -> p.getCode().equals(updatedProduct.getCode()))
                .findFirst();

        if (existingProduct.isPresent()) {
            Product productToUpdate = existingProduct.get();
            productToUpdate.setPrice(updatedProduct.getPrice());
            productToUpdate.setStock(updatedProduct.getStock());
            productToUpdate.setCategoryId(updatedProduct.getCategoryId());
            // Set other fields if necessary and if they exist in updatedProduct
            FileUtils.writeToFile(FILE_PATH, products);
            return true;
        }
        return false;
    }
}
