package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.VehicleRequestDAO;

@WebServlet("/RejectVehicleServlet")
public class RejectVehicleServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));

        VehicleRequestDAO dao = new VehicleRequestDAO();
        dao.updateStatus(vehicleId, "REJECTED");

        response.sendRedirect(request.getContextPath() + "/AdminRequestsServlet");
    }
}