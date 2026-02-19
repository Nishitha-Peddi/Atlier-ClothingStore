package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import db.DBConnection;
import model.Product;

public class ProductVariantDAO {

    public Product getFullProductDetails(int productId) {
        Product p = null;
        String productSql = "SELECT * FROM products WHERE id = ?";
        
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(productSql)) {
            
            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Product();
                    p.setId(rs.getInt("id"));
                    p.setName(rs.getString("name"));
                    p.setDescription(rs.getString("description"));
                    p.setBrand(rs.getString("brand"));
                    p.setCategoryId(rs.getInt("category_id"));
                    p.setBasePrice(rs.getDouble("base_price"));
                    p.setImageUrl(rs.getString("image_url"));
                    
                    p.setVariants(getVariantsByProductId(productId, con));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return p;
    }

    private List<Product.ProductVariant> getVariantsByProductId(int productId, Connection con) {
        List<Product.ProductVariant> vList = new ArrayList<>();
        String variantSql = "SELECT id, size, color, stock FROM product_variants WHERE product_id = ?";
        
        try (PreparedStatement ps = con.prepareStatement(variantSql)) {
            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product.ProductVariant v = new Product.ProductVariant();
                    v.setId(rs.getInt("id"));
                    v.setProductId(productId);
                    v.setSize(rs.getString("size"));
                    v.setColor(rs.getString("color"));
                    v.setStock(rs.getInt("stock"));
                    vList.add(v); 
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return vList;
    }
}