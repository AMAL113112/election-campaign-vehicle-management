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

@WebServlet("/UpdateVehicleRateServlet")
public class UpdateVehicleRateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));
        double rate = Double.parseDouble(request.getParameter("rate"));

        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE vehicles SET cost_per_km=? WHERE vehicle_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, rate);
            ps.setInt(2, vehicleId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("AdminApproved.jsp");
    }
}
