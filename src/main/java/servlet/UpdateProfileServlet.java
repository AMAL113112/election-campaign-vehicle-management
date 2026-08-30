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

@WebServlet("/UpdateProfileServlet")
public class UpdateProfileServlet extends HttpServlet {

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

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        try {

            int userId = Integer.parseInt(session.getAttribute("userId").toString());

            User user = new User();

            user.setUserId(userId);
            user.setName(request.getParameter("name"));
            user.setUsername(request.getParameter("username"));
            user.setEmail(request.getParameter("email"));
            user.setPassword(request.getParameter("password"));
            user.setPhone(request.getParameter("phone"));

            boolean updated = userDAO.updateUser(user);

            if (updated) {

                // Update session values
                session.setAttribute("username", user.getUsername());
                session.setAttribute("name", user.getName());

                response.sendRedirect("UserSettings.jsp?success=Profile updated successfully");

            } else {

                response.sendRedirect("EditProfileServlet?error=Profile update failed");

            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("EditProfileServlet?error=Something went wrong");
        }
    }
}