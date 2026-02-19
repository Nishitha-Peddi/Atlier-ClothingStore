package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.UserDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // 1. GET method: Shows the login page when you visit /login
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    // 2. POST method: Processes the data when you click "Sign in"
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("uEmail");
        String pass = request.getParameter("uPass");

        UserDAO dao = new UserDAO();
        if(dao.validateLogin(email, pass)) {
            HttpSession session = request.getSession();
            session.setAttribute("user", email);
            response.sendRedirect("home"); 
        } else {
            request.setAttribute("error", "Invalid email or password.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}