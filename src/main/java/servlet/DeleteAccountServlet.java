package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import util.DBConnection;

@WebServlet("/DeleteAccountServlet")
public class DeleteAccountServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // Block if session expired
        if (session.getAttribute("userId") == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        int userId = Integer.parseInt(session.getAttribute("userId").toString());
        String password = request.getParameter("password");

        try (Connection con = DBConnection.getConnection()) {

            // 1️⃣ Verify password
            String checkSql = "SELECT * FROM users WHERE user_id=? AND password=?";
            PreparedStatement psCheck = con.prepareStatement(checkSql);
            psCheck.setInt(1, userId);
            psCheck.setString(2, password);
            var rs = psCheck.executeQuery();

            if (!rs.next()) {
                response.sendRedirect("DeleteAccount.jsp?error=Invalid Password");
                return;
            }

            // 2️⃣ Delete vehicle usage first (FK dependency)
            String deleteUsageSql =
                    "DELETE FROM vehicle_usage WHERE vehicle_id IN " +
                    "(SELECT vehicle_id FROM vehicles WHERE user_id=?)";
            PreparedStatement psUsage = con.prepareStatement(deleteUsageSql);
            psUsage.setInt(1, userId);
            psUsage.executeUpdate();

            // 3️⃣ Delete vehicles
            String deleteVehicleSql = "DELETE FROM vehicles WHERE user_id=?";
            PreparedStatement psVehicle = con.prepareStatement(deleteVehicleSql);
            psVehicle.setInt(1, userId);
            psVehicle.executeUpdate();

            // 4️⃣ Finally delete user
            String deleteUserSql = "DELETE FROM users WHERE user_id=?";
            PreparedStatement psDelete = con.prepareStatement(deleteUserSql);
            psDelete.setInt(1, userId);
            psDelete.executeUpdate();

            // 5️⃣ Clear session and logout
            session.invalidate();
            response.sendRedirect("Login.jsp?msg=Account Deleted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("DeleteAccount.jsp?error=Something Went Wrong");
        }
    }
}
