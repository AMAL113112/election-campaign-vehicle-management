package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import util.DBConnection;

@WebServlet("/DeleteUsageServlet")
public class DeleteUsageServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int usageId = Integer.parseInt(request.getParameter("usageId"));
        int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));

        try (Connection con = DBConnection.getConnection()) {

            String sql = "DELETE FROM vehicle_usage WHERE usage_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, usageId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("ViewUsage.jsp?vehicleId=" + vehicleId);
    }
}
