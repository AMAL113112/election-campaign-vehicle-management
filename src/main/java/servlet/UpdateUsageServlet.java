package servlet;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import util.DBConnection;

@WebServlet("/UpdateUsageServlet")
public class UpdateUsageServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int usageId = Integer.parseInt(request.getParameter("usageId"));
        int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));
        String location = request.getParameter("location");
        int distance = Integer.parseInt(request.getParameter("distance"));

        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE vehicle_usage SET location=?, distance=? WHERE usage_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, location);
            ps.setInt(2, distance);
            ps.setInt(3, usageId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("ViewUsage.jsp?vehicleId=" + vehicleId);
    }
}
