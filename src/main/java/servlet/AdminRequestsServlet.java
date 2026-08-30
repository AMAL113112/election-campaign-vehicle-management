package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.VehicleRequestDAO;
import model.VehicleRequest;

@WebServlet("/AdminRequestsServlet")
public class AdminRequestsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private VehicleRequestDAO vehicleRequestDAO;

    @Override
    public void init() throws ServletException {
        vehicleRequestDAO = new VehicleRequestDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<VehicleRequest> requestList = vehicleRequestDAO.getPendingVehicleRequests();

        request.setAttribute("requestList", requestList);

        request.getRequestDispatcher("AdminRequests.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}