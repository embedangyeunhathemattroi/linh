package com.example.demo_linhs.respository;

import com.example.demo_linhs.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class ProductRepository {

    private List<Product> list = new ArrayList<>(
            Arrays.asList(
                    new Product(1L, "iPhone 13", "Apple", 10, "iphone13.jpg"),
                    new Product(2L, "Galaxy S22", "Samsung", 8, "s22.jpg"),
                    new Product(3L, "Xiaomi 12", "Xiaomi", 15, "xiaomi12.jpg")
            )
    );

    //  phải bắt đầu từ ID lớn hơn data mẫu
    private static Long idCounter = 4L;

    public List<Product> findAll() {
        return list;
    }

    public void save(Product p) {
        p.setId(idCounter++);
        list.add(p);
    }

    public Product findById(Long id) {
        return list.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void update(Product product) {
        Product old = findById(product.getId());
        if (old != null) {
            old.setProductName(product.getProductName());
            old.setBrand(product.getBrand());
            old.setStockQuantity(product.getStockQuantity());
            old.setImage(product.getImage());
        }
    }

    public void delete(Long id) {
        list.removeIf(p -> p.getId().equals(id));
    }

    public List<Product> search(String keyword) {
        return list.stream()
                .filter(p ->
                        p.getProductName().toLowerCase().contains(keyword.toLowerCase()) ||
                                p.getBrand().toLowerCase().contains(keyword.toLowerCase())
                )
                .toList();
    }
}