package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.VehicleDAO;
import dao.VehicleUsageDAO;
import model.Vehicle;
import model.VehicleUsage;

@WebServlet("/AdminViewUsageServlet")
public class AdminViewUsageServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private VehicleDAO vehicleDAO;
    private VehicleUsageDAO vehicleUsageDAO;

    @Override
    public void init() throws ServletException {
        vehicleDAO = new VehicleDAO();
        vehicleUsageDAO = new VehicleUsageDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));

            // Get vehicle details
            Vehicle vehicle = vehicleDAO.getVehicleById(vehicleId);

            // Get usage history
            List<VehicleUsage> usageList = vehicleUsageDAO.getUsageHistory(vehicleId);

            // Get total KM
            int totalKM = vehicleUsageDAO.getTotalKM(vehicleId);

            request.setAttribute("vehicle", vehicle);
            request.setAttribute("usageList", usageList);
            request.setAttribute("totalKM", totalKM);

            request.getRequestDispatcher("AdminViewUsage.jsp").forward(request, response);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}