package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.VehicleUsageDAO;
import model.VehicleUsage;

@WebServlet("/ViewUsageServlet")
public class ViewUsageServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private VehicleUsageDAO vehicleUsageDAO;

    @Override
    public void init() throws ServletException {
        vehicleUsageDAO = new VehicleUsageDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getSession().getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        try {

            int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));

            List<VehicleUsage> usageList =
                    vehicleUsageDAO.getUsageHistory(vehicleId);

            request.setAttribute("vehicleId", vehicleId);
            request.setAttribute("usageList", usageList);

            request.getRequestDispatcher("/VehicleUsageDetails.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/UserVehicles.jsp");
        }
    }
}