package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import db.DBConnection;
import model.CartItem; 
import model.Product;

public class CartDAO {
    
    // 1. ADDS OR UPDATES ITEM WHEN CLICKED FROM PRODUCT PAGE
    public boolean addToBag(int userId, int variantId, int quantity) {
        String checkSql = "SELECT id, quantity FROM cart WHERE user_id = ? AND variant_id = ?";
        String updateSql = "UPDATE cart SET quantity = ? WHERE id = ?";
        String insertSql = "INSERT INTO cart (user_id, variant_id, quantity) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement psCheck = con.prepareStatement(checkSql);
            psCheck.setInt(1, userId);
            psCheck.setInt(2, variantId);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                int newQty = rs.getInt("quantity") + quantity;
                PreparedStatement psUpdate = con.prepareStatement(updateSql);
                psUpdate.setInt(1, newQty);
                psUpdate.setInt(2, rs.getInt("id"));
                return psUpdate.executeUpdate() > 0;
            } else {
                PreparedStatement psInsert = con.prepareStatement(insertSql);
                psInsert.setInt(1, userId);
                psInsert.setInt(2, variantId);
                psInsert.setInt(3, quantity);
                return psInsert.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // 2. FETCHES ALL ITEMS TO DISPLAY IN THE BAG PAGE
    public List<CartItem> getBagDetails(int userId) {
        List<CartItem> list = new ArrayList<>();
        // Note: Added v.id AS variant_id so your JSP buttons have the correct ID to send back
        String sql = "SELECT c.id AS cart_id, c.quantity, v.id AS variant_id, v.size, v.color, p.name, p.base_price, p.image_url " +
                     "FROM cart c " +
                     "JOIN product_variants v ON c.variant_id = v.id " +
                     "JOIN products p ON v.product_id = p.id " +
                     "WHERE c.user_id = ?";
        
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                CartItem item = new CartItem();
                item.setId(rs.getInt("cart_id"));
                item.setQuantity(rs.getInt("quantity"));
                
                Product p = new Product();
                p.setName(rs.getString("name"));
                p.setBasePrice(rs.getDouble("base_price"));
                p.setImageUrl(rs.getString("image_url"));
                item.setProduct(p);
                
                Product.ProductVariant v = new Product.ProductVariant();
                v.setId(rs.getInt("variant_id")); // Essential for the buttons to work!
                v.setSize(rs.getString("size"));
                v.setColor(rs.getString("color"));
                item.setVariant(v);
                
                list.add(item);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // 3. REMOVES A SPECIFIC ITEM ROW
    public boolean removeItemFromBag(int userId, int variantId) {
        String sql = "DELETE FROM cart WHERE user_id = ? AND variant_id = ?";
        try (Connection conn = DBConnection.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, variantId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. GETS QUANTITY (Needed for +/- button logic)
    public int getQuantity(int userId, int variantId) {
        int qty = 0;
        String sql = "SELECT quantity FROM cart WHERE user_id = ? AND variant_id = ?";
        try (Connection conn = DBConnection.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, variantId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                qty = rs.getInt("quantity");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return qty;
    }

    // 5. UPDATES QUANTITY (Needed for +/- button logic)
    public boolean updateQuantity(int userId, int variantId, int newQty) {
        String sql = "UPDATE cart SET quantity = ? WHERE user_id = ? AND variant_id = ?";
        try (Connection conn = DBConnection.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, newQty);
            ps.setInt(2, userId);
            ps.setInt(3, variantId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}