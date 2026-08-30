package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.VehicleDAO;
import model.Vehicle;

@WebServlet("/UserVehiclesServlet")
public class UserVehiclesServlet extends HttpServlet {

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

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        List<Vehicle> vehicleList = vehicleDAO.getVehiclesByUserId(userId);

        request.setAttribute("vehicleList", vehicleList);

        request.getRequestDispatcher("/UserVehicles.jsp")
               .forward(request, response);
    }
}