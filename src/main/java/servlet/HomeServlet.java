package servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import dao.ProductDAO;
import model.Product;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Capture the category ID from the button click (e.g., home?catId=1)
        String catIdParam = request.getParameter("catId"); 
        ProductDAO dao = new ProductDAO();
        List<Product> products;

        // 2. Logic: If catId exists, use the filtered method. Otherwise, show all.
        if (catIdParam != null && !catIdParam.isEmpty()) {
            int categoryId = Integer.parseInt(catIdParam);
            products = dao.getProductsByCategory(categoryId); 
        } else {
            products = dao.getAllProducts(); 
        }

        // 3. Forward to the same home.jsp
        request.setAttribute("productList", products);
        request.getRequestDispatcher("home.jsp").forward(request, response);
    }
}