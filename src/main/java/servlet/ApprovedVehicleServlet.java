package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.VehicleDAO;
import model.Vehicle;

@WebServlet("/ApprovedVehicleServlet")
public class ApprovedVehicleServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Optional: Protect this page
        if (request.getSession().getAttribute("userId") == null ||
            !"ADMIN".equals(request.getSession().getAttribute("role"))) {

            response.sendRedirect("Login.jsp");
            return;
        }

        VehicleDAO dao = new VehicleDAO();

        List<Vehicle> vehicles = dao.getApprovedVehicles();

        request.setAttribute("vehicles", vehicles);

        request.getRequestDispatcher("AdminApproved.jsp")
               .forward(request, response);
    }
}