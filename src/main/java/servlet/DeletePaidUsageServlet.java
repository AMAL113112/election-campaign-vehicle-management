package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import util.DBConnection;

@WebServlet("/DeletePaidUsageServlet")
public class DeletePaidUsageServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int usageId = Integer.parseInt(request.getParameter("usageId"));
        int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));

        try (Connection con = DBConnection.getConnection()) {

            // DELETE a single paid record
            String sql = "DELETE FROM vehicle_usage WHERE usage_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, usageId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Redirect back to history page
        response.sendRedirect("AdminPaymentHistory.jsp?vehicleId=" + vehicleId);
    }
}
