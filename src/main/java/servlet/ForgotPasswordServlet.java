package servlet;

import java.io.IOException;
import java.util.Random;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.UserDAO;
import model.User;
import util.EmailUtility;

@WebServlet("/ForgotPasswordServlet")
public class ForgotPasswordServlet extends HttpServlet {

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
        String email = request.getParameter("email");

        try {

            User user = userDAO.findUserByUsernameAndEmail(username, email);

            if (user == null) {
                response.sendRedirect(
                        "ForgotPassword.jsp?error=Invalid username or email");
                return;
            }

            // Generate 6-digit OTP
            String otp = String.valueOf(100000 + new Random().nextInt(900000));

            // Store values in session
            HttpSession session = request.getSession();

            session.setAttribute("resetUserId", user.getUserId());
            session.setAttribute("resetOtp", otp);

            // Send OTP email
            String subject = "Password Reset OTP - Election Vehicle System";

            String message =
                    "Dear " + user.getName() + ",\n\n"
                  + "Your OTP for password reset is: " + otp + "\n\n"
                  + "If you did not request this request, please ignore this email.\n\n"
                  + "Regards,\n"
                  + "Election Campaign Vehicle Manager";

            EmailUtility.sendEmail(user.getEmail(), subject, message);

            response.sendRedirect(
                    "ResetPassword.jsp?info=OTP sent to your email");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(
                    "ForgotPassword.jsp?error=Something went wrong");
        }
    }
}