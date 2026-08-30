package servlet;

import java.io.IOException;

import dao.PaymentDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.PaymentDetails;

@WebServlet("/AdminPaymentDetailsServlet")
public class AdminPaymentDetailsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private PaymentDAO paymentDAO;

    @Override
    public void init() throws ServletException {
        paymentDAO = new PaymentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get vehicle ID from URL
        int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));

        // Fetch payment details
        PaymentDetails payment = paymentDAO.getPaymentDetails(vehicleId);

        // Send data to JSP
        request.setAttribute("payment", payment);

        // Forward to JSP
        request.getRequestDispatcher("AdminPaymentDetails.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}