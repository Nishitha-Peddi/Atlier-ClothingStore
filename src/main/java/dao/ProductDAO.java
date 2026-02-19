package dao;

import java.sql.*;
import java.util.*;
import db.DBConnection;
import model.Product;
import model.Category;

public class ProductDAO {

    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM categories");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Category(rs.getInt("id"), rs.getString("name")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean saveProduct(Product p) {
        String sqlProduct = "INSERT INTO products (name, description, brand, category_id, base_price, image_url) VALUES (?,?,?,?,?,?)";
        String sqlVariant = "INSERT INTO product_variants (product_id, size, color, stock) VALUES (?,?,?,?)";
        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);
            int newId = 0;

            try (PreparedStatement psProd = con.prepareStatement(sqlProduct, Statement.RETURN_GENERATED_KEYS)) {
                psProd.setString(1, p.getName());
                psProd.setString(2, p.getDescription());
                psProd.setString(3, p.getBrand());
                psProd.setInt(4, p.getCategoryId());
                psProd.setDouble(5, p.getBasePrice());
                psProd.setString(6, p.getImageUrl());
                psProd.executeUpdate();

                try (ResultSet rs = psProd.getGeneratedKeys()) {
                    if (rs.next()) newId = rs.getInt(1);
                }
            }

            if (newId > 0 && p.getVariants() != null && !p.getVariants().isEmpty()) {
                try (PreparedStatement psVar = con.prepareStatement(sqlVariant)) {
                    for (Product.ProductVariant v : p.getVariants()) {
                        if (v.getSize() == null || v.getSize().isEmpty()) continue;
                        psVar.setInt(1, newId);
                        psVar.setString(2, v.getSize());
                        psVar.setString(3, v.getColor());
                        psVar.setInt(4, v.getStock());
                        psVar.addBatch();
                    }
                    psVar.executeBatch();
                }
                con.commit();
                return true;
            }
            con.rollback();
            return false;
        } catch (Exception e) {
            try { if (con != null) con.rollback(); } catch (SQLException ex) {}
            e.printStackTrace();
            return false;
        } finally {
            try { if (con != null) con.close(); } catch (SQLException e) {}
        }
    }

    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM products ORDER BY id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Product p = mapProductFromResultSet(rs);
                p.setVariants(getVariantsByProductId(p.getId()));
                list.add(p);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public List<Product> getProductsByCategory(int categoryId) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE category_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product p = mapProductFromResultSet(rs);
                    p.setVariants(getVariantsByProductId(p.getId()));
                    list.add(p);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    private List<Product.ProductVariant> getVariantsByProductId(int productId) {
        List<Product.ProductVariant> vList = new ArrayList<>();
        String sql = "SELECT id, product_id, size, color, stock FROM product_variants WHERE product_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product.ProductVariant v = new Product.ProductVariant();
                    v.setId(rs.getInt("id"));
                    v.setProductId(rs.getInt("product_id"));
                    v.setSize(rs.getString("size"));
                    v.setColor(rs.getString("color"));
                    v.setStock(rs.getInt("stock"));
                    vList.add(v);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return vList;
    }

    private Product mapProductFromResultSet(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setDescription(rs.getString("description"));
        p.setBrand(rs.getString("brand"));
        p.setCategoryId(rs.getInt("category_id"));
        p.setBasePrice(rs.getDouble("base_price"));
        p.setImageUrl(rs.getString("image_url"));
        return p;
    }
}