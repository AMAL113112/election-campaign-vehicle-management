package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.UserDAO;
import model.User;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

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

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username != null) {
            username = username.trim();
        }

        try {

            User user = userDAO.login(username, password);

            if (user != null) {

                HttpSession session = request.getSession();

                session.setAttribute("userId", user.getUserId());
                session.setAttribute("name", user.getName());
                session.setAttribute("username", user.getUsername());
                session.setAttribute("role", user.getRole());

                if ("ADMIN".equalsIgnoreCase(user.getRole())) {
                    response.sendRedirect(request.getContextPath() + "/AdminDashboard.jsp");
                } else {
                    response.sendRedirect(request.getContextPath() + "/UserHome.jsp");
                }

            } else {

                response.sendRedirect(request.getContextPath() + "/Login.jsp?error=1");

            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(request.getContextPath()
                    + "/Login.jsp?error=Something went wrong");
        }
    }
}