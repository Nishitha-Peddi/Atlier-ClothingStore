package servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.ProductDAO;
import model.Category;

@WebServlet("/loadAddProduct")
public class LoadAddProductServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ProductDAO dao = new ProductDAO();
        
        // Fetch categories from DB
        List<Category> list = dao.getAllCategories();
        
        // Pass list to request scope
        request.setAttribute("categoryList", list);
        
        // Forward to the JSP page
        request.getRequestDispatcher("add-product.jsp").forward(request, response);
    }
}