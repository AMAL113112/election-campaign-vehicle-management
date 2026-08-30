package servlet;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import util.DBConnection;

@WebServlet("/ResetPaymentServlet")
public class ResetPaymentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));

        try (Connection con = DBConnection.getConnection()) {

            // Reset all to unpaid again
            String sql = "UPDATE vehicle_usage SET payment_status='PENDING' WHERE vehicle_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, vehicleId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("AdminPayments.jsp");
    }
}
