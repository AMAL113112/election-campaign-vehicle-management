package servlet;

import java.io.File;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

import dao.VehicleRequestDAO;

@WebServlet("/RequestVehicleServlet")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024 * 2,
        maxFileSize = 1024 * 1024 * 10,
        maxRequestSize = 1024 * 1024 * 50
)
public class RequestVehicleServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String UPLOAD_DIR = "uploads";

    private VehicleRequestDAO vehicleRequestDAO;

    @Override
    public void init() throws ServletException {
        vehicleRequestDAO = new VehicleRequestDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String vehicleName = request.getParameter("vehicleName");
        String vehicleNumber = request.getParameter("vehicleNumber");
        String purpose = request.getParameter("purpose");

        if (vehicleName != null) {
            vehicleName = vehicleName.trim();
        }

        if (vehicleNumber != null) {
            vehicleNumber = vehicleNumber.trim();
        }

        if (purpose != null) {
            purpose = purpose.trim();
        }

        if (vehicleName == null || vehicleName.isEmpty()
                || vehicleNumber == null || vehicleNumber.isEmpty()
                || purpose == null || purpose.isEmpty()) {

            response.sendRedirect(request.getContextPath()
                    + "/RequestVehicle.jsp?req=error");
            return;
        }

        try {

            String uploadPath = getServletContext().getRealPath("")
                    + File.separator + UPLOAD_DIR;

            File uploadFolder = new File(uploadPath);

            if (!uploadFolder.exists()) {
                uploadFolder.mkdirs();
            }

            String vehiclePhoto =
                    uploadFile(request.getPart("vehiclePhoto"), uploadPath);

            String rcBook =
                    uploadFile(request.getPart("rcBook"), uploadPath);

            String insuranceCertificate =
                    uploadFile(request.getPart("insuranceCertificate"), uploadPath);

            String pucCertificate =
                    uploadFile(request.getPart("pucCertificate"), uploadPath);

            String drivingLicense =
                    uploadFile(request.getPart("drivingLicense"), uploadPath);

            String ownerIdProof =
                    uploadFile(request.getPart("ownerIdProof"), uploadPath);

            boolean result = vehicleRequestDAO.insertVehicle(
                    userId,
                    vehicleName,
                    vehicleNumber,
                    purpose,
                    vehiclePhoto,
                    rcBook,
                    insuranceCertificate,
                    pucCertificate,
                    drivingLicense,
                    ownerIdProof);

            if (result) {

                response.sendRedirect(request.getContextPath()
                        + "/UserHome.jsp?req=success");

            } else {

                response.sendRedirect(request.getContextPath()
                        + "/RequestVehicle.jsp?req=error");
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(request.getContextPath()
                    + "/RequestVehicle.jsp?req=error");
        }
    }

    private String uploadFile(Part part, String uploadPath)
            throws IOException {

        if (part == null || part.getSize() == 0) {
            return null;
        }

        String originalFileName =
                new File(part.getSubmittedFileName()).getName();

        String fileName =
                System.currentTimeMillis() + "_" + originalFileName;

        part.write(uploadPath + File.separator + fileName);

        return fileName;
    }
}