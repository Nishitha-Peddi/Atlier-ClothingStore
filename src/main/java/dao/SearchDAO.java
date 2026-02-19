package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import db.DBConnection;
import model.Product;

public class SearchDAO {

    /**
     * Searches for products based on a keyword.
     * Searches across name, brand, and description.
     */
    public List<Product> searchByKeyword(String keyword) {
        List<Product> list = new ArrayList<>();
        // Using SQL LIKE to find 'jeans' anywhere in the name or brand
        String sql = "SELECT * FROM products WHERE name LIKE ? OR brand LIKE ? OR description LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            // The % signs allow the DB to find "Slim Jeans" or "Jeans Blue"
            String pattern = "%" + keyword + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setString(3, pattern);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product p = new Product();
                    p.setId(rs.getInt("id"));
                    p.setName(rs.getString("name"));
                    p.setBrand(rs.getString("brand"));
                    p.setBasePrice(rs.getDouble("base_price"));
                    p.setImageUrl(rs.getString("image_url"));
                    p.setDescription(rs.getString("description"));
                    list.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}