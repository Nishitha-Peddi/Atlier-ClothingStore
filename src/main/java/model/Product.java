package model;

import java.util.ArrayList;
import java.util.List;

public class Product {
    private int id;
    private String name;
    private String description;
    private String brand;
    private int categoryId;
    private double basePrice; // Added back to match SQL and JSP
    private String imageUrl;
    private List<ProductVariant> variants = new ArrayList<>();

    public Product() {}

    public void addVariant(ProductVariant variant) {
        this.variants.add(variant);
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    // Added basePrice getter and setter
    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }
    
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    public List<ProductVariant> getVariants() { return variants; }
    public void setVariants(List<ProductVariant> variants) { this.variants = variants; }

    // --- INNER CLASS FOR VARIANTS ---
    public static class ProductVariant {
        private int id;
        private int productId;
        private String size;
        private String color;
        private int stock;

        // Default constructor
        public ProductVariant() {}

        // Parameterized constructor
        public ProductVariant(String size, String color, int stock) {
            this.size = size;
            this.color = color;
            this.stock = stock;
        }

        // Getters and Setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public int getProductId() { return productId; }
        public void setProductId(int productId) { this.productId = productId; }
        public String getSize() { return size; }
        public void setSize(String size) { this.size = size; }
        public String getColor() { return color; }
        public void setColor(String color) { this.color = color; }
        public int getStock() { return stock; }
        public void setStock(int stock) { this.stock = stock; }
    }
}