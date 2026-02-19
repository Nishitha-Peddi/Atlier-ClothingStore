package servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.ProductVariantDAO;
import dao.ProductDAO;
import model.Product;

@WebServlet("/productDetails")
public class ProductDetailServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            response.sendRedirect("home");
            return;
        }

        try {
            int productId = Integer.parseInt(idParam);
            ProductVariantDAO detailDao = new ProductVariantDAO();
            Product product = detailDao.getFullProductDetails(productId);

            if (product != null) {
                // Fetch related products using existing ProductDAO
                ProductDAO pDao = new ProductDAO();
                List<Product> related = pDao.getProductsByCategory(product.getCategoryId());
                related.removeIf(p -> p.getId() == productId);

                request.setAttribute("product", product);
                request.setAttribute("relatedProducts", related);
                request.getRequestDispatcher("product-details.jsp").forward(request, response);
            } else {
                response.sendRedirect("home");
            }
        } catch (Exception e) { response.sendRedirect("home"); }
    }
}