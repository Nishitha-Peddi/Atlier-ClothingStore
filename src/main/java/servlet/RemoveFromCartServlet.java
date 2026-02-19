package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.CartDAO;

/**
 * Servlet implementation for removing an item from the shopping bag.
 * This servlet handles the backend deletion and refreshes the cart view.
 */
@WebServlet("/removeFromCart")
public class RemoveFromCartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // 1. Retrieve the variantId from the request parameter
            String variantIdParam = request.getParameter("variantId");
            
            if (variantIdParam != null && !variantIdParam.isEmpty()) {
                int variantId = Integer.parseInt(variantIdParam);
                
                // Hardcoded userId for testing (Nishita Peddi)
                int userId = 1; 

                // 2. Initialize DAO and perform the deletion
                CartDAO dao = new CartDAO();
                boolean isRemoved = dao.removeItemFromBag(userId, variantId);
                
                // Optional: You could add a console log to verify
                if (isRemoved) {
                    System.out.println("Item with Variant ID " + variantId + " removed for User " + userId);
                }
            }
        } catch (NumberFormatException e) {
            // Log error if variantId is not a valid integer
            System.err.println("Error: Invalid Variant ID format.");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 3. Redirect back to the viewCart servlet to refresh the Bag UI
        // This ensures the user sees the updated list immediately
        response.sendRedirect("viewCart");
    }
}