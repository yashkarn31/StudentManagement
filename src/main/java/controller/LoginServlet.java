package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.StudentDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

	@Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try {
            StudentDAO dao = new StudentDAO();

            if (dao.checkAdmin(username, password)) {

                // Create session
                HttpSession session = req.getSession();
                session.setAttribute("username", username);

                resp.sendRedirect("ListStudentServlet");  // dashboard
            } else {
                // Wrong login → send back with error message
                req.setAttribute("error", "Invalid username or password");
                req.getRequestDispatcher("login.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
