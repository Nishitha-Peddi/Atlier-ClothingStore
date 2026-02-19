package servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.SearchDAO; // Now importing the new DAO
import model.Product;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String query = request.getParameter("query"); // Gets "jeans" from URL
        SearchDAO searchDao = new SearchDAO();
        List<Product> results;

        if (query != null && !query.trim().isEmpty()) {
            // Use the specialized SearchDAO method
            results = searchDao.searchByKeyword(query);
        } else {
            // If search is empty, you can still use ProductDAO to get everything
            results = new dao.ProductDAO().getAllProducts();
        }

        // Set the results to the same attribute name used in home.jsp
        request.setAttribute("productList", results);
        
        // Forward back to your home grid
        request.getRequestDispatcher("home.jsp").forward(request, response);
    }
}