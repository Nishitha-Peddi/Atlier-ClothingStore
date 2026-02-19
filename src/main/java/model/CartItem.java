package model;

public class CartItem {
    private int id;
    private int quantity;
    private Product product;
    private Product.ProductVariant variant;

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    
    public Product.ProductVariant getVariant() { return variant; }
    public void setVariant(Product.ProductVariant variant) { this.variant = variant; }
}