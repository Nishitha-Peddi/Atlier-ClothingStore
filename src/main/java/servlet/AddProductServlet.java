package servlet;

import java.io.IOException;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.ProductDAO;
import model.Product;

@WebServlet("/saveProduct")
public class AddProductServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // ========= 1. CREATE PRODUCT OBJECT =========
            Product p = new Product();

            // Mapping parameters from your JSP
            p.setName(trim(request.getParameter("name")));
            p.setBrand(trim(request.getParameter("brand")));
            p.setDescription(trim(request.getParameter("description")));
            p.setImageUrl(trim(request.getParameter("image_url")));

            // Category ID mapping
            String catIdStr = request.getParameter("category_id");
            if (!isEmpty(catIdStr)) {
                p.setCategoryId(Integer.parseInt(catIdStr));
            }

            // Capture Base Price (Restored based on SQL/DAO changes)
            String basePriceStr = request.getParameter("base_price");
            if (!isEmpty(basePriceStr)) {
                p.setBasePrice(Double.parseDouble(basePriceStr));
            }

            // ========= 2. GET SINGLE VARIANT DATA =========
            String size = trim(request.getParameter("size"));
            String color = trim(request.getParameter("color"));
            String stockStr = trim(request.getParameter("stock"));

            System.out.println("=== PROCESSING FORM DATA ===");
            System.out.println("Product: " + p.getName() + " | Price: " + p.getBasePrice());

            // ========= 3. VALIDATE & ATTACH VARIANT =========
            // We create a list for the DAO's batch logic, even if it's just one variant
            List<Product.ProductVariant> variantList = new ArrayList<>();

            if (!isEmpty(size) && !isEmpty(color) && !isEmpty(stockStr)) {
                
                Product.ProductVariant variant = new Product.ProductVariant();
                variant.setSize(size);
                variant.setColor(color);
                variant.setStock(Integer.parseInt(stockStr));
                
                variantList.add(variant);
                p.setVariants(variantList);
                
                System.out.println("Attached Variant: " + size + " / " + color + " (Stock: " + stockStr + ")");
            }

            // ========= 4. EXECUTE DATABASE SAVE =========
            ProductDAO dao = new ProductDAO();
            boolean success = dao.saveProduct(p);

            if (success) {
                // Redirect back with success message
                response.sendRedirect("loadAddProduct?msg=Success");
            } else {
                response.sendRedirect("loadAddProduct?msg=Error");
            }

        } catch (NumberFormatException e) {
            System.err.println("Numerical Parse Error: " + e.getMessage());
            response.sendRedirect("loadAddProduct?msg=InvalidNumber");
        } catch (Exception e) {
            System.err.println("Servlet Error: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("loadAddProduct?msg=Error");
        }
    }

    // ========= HELPER METHODS =========
    private String trim(String s) {
        return s == null ? "" : s.trim();
    }

    private boolean isEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }
}