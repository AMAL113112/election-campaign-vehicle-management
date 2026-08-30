package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import util.DBConnection;

@WebServlet("/DeleteVehicleServlet")
public class DeleteVehicleServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null ||
            !"ADMIN".equals(session.getAttribute("role"))) {

            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));

        try (Connection con = DBConnection.getConnection()) {

            // Delete usage records first
            try (PreparedStatement ps1 =
                    con.prepareStatement("DELETE FROM vehicle_usage WHERE vehicle_id=?")) {

                ps1.setInt(1, vehicleId);
                ps1.executeUpdate();
            }

            // Delete vehicle
            try (PreparedStatement ps2 =
                    con.prepareStatement("DELETE FROM vehicles WHERE vehicle_id=?")) {

                ps2.setInt(1, vehicleId);
                ps2.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Redirect back to All Vehicles
        response.sendRedirect(request.getContextPath() + "/AdminVehiclesServlet");
    }
}