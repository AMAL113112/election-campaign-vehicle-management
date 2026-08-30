package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.UserDAO;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");

        // Trim inputs
        if (name != null) {
            name = name.trim();
        }
        if (username != null) {
            username = username.trim();
        }
        if (email != null) {
            email = email.trim();
        }
        if (phone != null) {
            phone = phone.trim();
        }

        // Basic validation
        if (name == null || name.isEmpty()
                || username == null || username.isEmpty()
                || email == null || email.isEmpty()
                || password == null || password.isEmpty()
                || phone == null || phone.isEmpty()) {

            response.sendRedirect(request.getContextPath()
                    + "/Register.jsp?msg=error");
            return;
        }

        try {

            boolean isSaved = userDAO.insertUser(
                    name,
                    username,
                    email,
                    password,
                    phone);

            if (isSaved) {

                response.sendRedirect(request.getContextPath()
                        + "/Register.jsp?msg=success");

            } else {

                response.sendRedirect(request.getContextPath()
                        + "/Register.jsp?msg=error");
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(request.getContextPath()
                    + "/Register.jsp?msg=error");
        }
    }
}