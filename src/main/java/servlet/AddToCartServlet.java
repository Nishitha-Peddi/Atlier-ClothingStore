package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.CartDAO;

@WebServlet("/addToCart")
public class AddToCartServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Replace with your actual session logic for the logged-in user
        int userId = 1; 
        
        int productId = Integer.parseInt(request.getParameter("productId"));
        int variantId = Integer.parseInt(request.getParameter("variantId"));
        int quantity = 1; 

        CartDAO dao = new CartDAO();
        boolean isAdded = dao.addToBag(userId, variantId, quantity);

        if (isAdded) {
            // Redirect back to product details with success status
            response.sendRedirect("productDetails?id=" + productId + "&status=success");
        } else {
            response.sendRedirect("productDetails?id=" + productId + "&status=error");
        }
    }
}
