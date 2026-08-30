package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.VehicleUsageDAO;

@WebServlet("/AddUsageServlet")
public class AddUsageServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private VehicleUsageDAO vehicleUsageDAO;

    @Override
    public void init() throws ServletException {
        vehicleUsageDAO = new VehicleUsageDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int vehicleId =
                    Integer.parseInt(request.getParameter("vehicleId"));

            String location =
                    request.getParameter("location");

            double distance =
                    Double.parseDouble(request.getParameter("distance"));

            boolean success =
                    vehicleUsageDAO.insertUsage(
                            vehicleId,
                            location,
                            distance);

            if (success) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/ApprovedVehicleServlet?success=Usage added successfully");

            } else {

                response.sendRedirect(
                        request.getContextPath()
                        + "/ApprovedVehicleServlet?error=Unable to save usage");
            }

        } catch (NumberFormatException e) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/ApprovedVehicleServlet?error=Invalid distance");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(
                    request.getContextPath()
                    + "/ApprovedVehicleServlet?error=Something went wrong");
        }
    }
}