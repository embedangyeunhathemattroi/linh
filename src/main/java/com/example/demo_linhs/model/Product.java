package com.example.demo_linhs.model;

import jakarta.validation.constraints.*;

public class Product {

    private Long id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(min = 3, max = 100, message = "Tên từ 3 - 100 ký tự")
    private String productName;

    @NotBlank(message = "Hãng không được để trống")
    private String brand;

    @Min(value = 0, message = "Số lượng phải >= 0")
    private int stockQuantity;

    private String image; // tên file ảnh

    public Product(){}

    public Product(Long id, String productName, String brand, int stockQuantity, String image) {
        this.id = id;
        this.productName = productName;
        this.brand = brand;
        this.stockQuantity = stockQuantity;
        this.image = image;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}