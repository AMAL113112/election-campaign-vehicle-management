package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.VehicleDAO;
import model.Vehicle;

@WebServlet("/AdminVehicleDocumentsServlet")
public class AdminVehicleDocumentsServlet extends HttpServlet {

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

        // Admin authentication
        if (session == null ||
            session.getAttribute("userId") == null ||
            !"ADMIN".equals(session.getAttribute("role"))) {

            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        String id = request.getParameter("vehicleId");

        if (id == null || id.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/AdminVehiclesServlet");
            return;
        }

        int vehicleId = Integer.parseInt(id);

        Vehicle vehicle = vehicleDAO.getVehicleDocuments(vehicleId);

        if (vehicle == null) {
            response.sendRedirect(request.getContextPath() + "/AdminVehiclesServlet");
            return;
        }

        request.setAttribute("vehicle", vehicle);

        request.getRequestDispatcher("/AdminVehicleDocuments.jsp")
               .forward(request, response);
    }
}