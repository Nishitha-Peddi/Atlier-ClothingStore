package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.CartDAO;

@WebServlet("/updateCart")
public class UpdateCartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // 1. Get parameters from the JSP links
            String variantIdParam = request.getParameter("variantId");
            String action = request.getParameter("action");
            
            if (variantIdParam != null && action != null) {
                int variantId = Integer.parseInt(variantIdParam);
                int userId = 1; // Testing ID for Nishita Peddi

                CartDAO dao = new CartDAO();

                // 2. Handle different actions based on the 'action' parameter
                if ("remove".equals(action)) {
                    // Directly remove the item regardless of quantity
                    dao.removeItemFromBag(userId, variantId);
                } 
                else if ("increase".equals(action)) {
                    // Fetch current quantity and increase by 1
                    int currentQty = dao.getQuantity(userId, variantId);
                    dao.updateQuantity(userId, variantId, currentQty + 1);
                } 
                else if ("decrease".equals(action)) {
                    // Fetch current quantity
                    int currentQty = dao.getQuantity(userId, variantId);
                    if (currentQty > 1) {
                        // Decrease quantity by 1
                        dao.updateQuantity(userId, variantId, currentQty - 1);
                    } else {
                        // If quantity is 1 and user clicks minus, remove it
                        dao.removeItemFromBag(userId, variantId);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 3. Redirect back to the viewCart servlet
        // This ensures the Bag page refreshes with the updated data and prices
        response.sendRedirect(request.getContextPath() + "/viewCart");
    }
}