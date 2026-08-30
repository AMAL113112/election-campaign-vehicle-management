package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.UserDAO;
import util.PasswordEncrypt;

@WebServlet("/ResetPasswordServlet")
public class ResetPasswordServlet extends HttpServlet {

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

        if (session == null
                || session.getAttribute("resetUserId") == null
                || session.getAttribute("resetOtp") == null) {

            response.sendRedirect(request.getContextPath()
                    + "/ForgotPassword.jsp?error=Session expired, try again");
            return;
        }

        int userId = (Integer) session.getAttribute("resetUserId");
        String sessionOtp = session.getAttribute("resetOtp").toString();

        String otp = request.getParameter("otp");
        String newPass = request.getParameter("newpass");
        String confPass = request.getParameter("confpass");

        if (otp != null) {
            otp = otp.trim();
        }

        if (!sessionOtp.equals(otp)) {

            response.sendRedirect(request.getContextPath()
                    + "/ResetPassword.jsp?error=Invalid OTP");
            return;
        }

        if (newPass == null || !newPass.equals(confPass)) {

            response.sendRedirect(request.getContextPath()
                    + "/ResetPassword.jsp?error=Passwords do not match");
            return;
        }

        try {

            String hashedPassword =
                    PasswordEncrypt.hashPassword(newPass);

            boolean updated =
                    userDAO.updatePassword(userId, hashedPassword);

            if (updated) {

                session.removeAttribute("resetUserId");
                session.removeAttribute("resetOtp");

                response.sendRedirect(request.getContextPath()
                        + "/Login.jsp?msg=Password updated successfully");

            } else {

                response.sendRedirect(request.getContextPath()
                        + "/ResetPassword.jsp?error=Unable to update password");
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(request.getContextPath()
                    + "/ResetPassword.jsp?error=Something went wrong");
        }
    }
}