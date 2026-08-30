package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.VehicleUsageDAO;
import model.VehicleUsage;

@WebServlet("/EditUsageServlet")
public class EditUsageServlet extends HttpServlet {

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

        HttpSession session = request.getSession(false);

        // Check if user is logged in
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        try {

            String usageIdParam = request.getParameter("usageId");

            if (usageIdParam == null || usageIdParam.trim().isEmpty()) {
                response.sendRedirect("DriverDashboard.jsp");
                return;
            }

            int usageId = Integer.parseInt(usageIdParam);

            VehicleUsage usage = vehicleUsageDAO.getUsageById(usageId);

            if (usage == null) {
                response.sendRedirect("DriverDashboard.jsp");
                return;
            }

            request.setAttribute("usage", usage);

            request.getRequestDispatcher("EditUsage.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendRedirect("DriverDashboard.jsp");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}