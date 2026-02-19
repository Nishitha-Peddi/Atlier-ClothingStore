package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import model.User;
import dao.UserDAO;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // 1. GET method: Shows the register page when you visit /register
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }

    // 2. POST method: Processes signup data
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User u = new User();
        u.setName(request.getParameter("uName"));
        u.setEmail(request.getParameter("uEmail"));
        u.setPassword(request.getParameter("uPass"));
        u.setPhone(request.getParameter("uPhone"));
        u.setAddress(request.getParameter("uAddress"));

        if(new UserDAO().registerUser(u)) {
            // Redirect to the clean /login URL after success
            response.sendRedirect("login"); 
        } else {
            request.setAttribute("error", "Registration failed. Try again.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}