package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.VehicleDAO;
import model.Vehicle;

@WebServlet("/AdminVehiclesServlet")
public class AdminVehiclesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private VehicleDAO vehicleDAO;

    @Override
    public void init() throws ServletException {
        vehicleDAO = new VehicleDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check whether the user is logged in as an admin
        if (session == null ||
            session.getAttribute("userId") == null ||
            !"ADMIN".equals(session.getAttribute("role"))) {

            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        // Fetch all vehicles
        List<Vehicle> vehicles = vehicleDAO.getAllVehicles();

        // Send data to JSP
        request.setAttribute("vehicles", vehicles);

        // Forward to the view
        request.getRequestDispatcher("/AdminVehicles.jsp")
               .forward(request, response);
    }
}