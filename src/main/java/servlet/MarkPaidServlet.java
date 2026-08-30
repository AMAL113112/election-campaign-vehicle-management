package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.PaymentDAO;

@WebServlet("/MarkPaidServlet")
public class MarkPaidServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private PaymentDAO paymentDAO;

    @Override
    public void init() throws ServletException {
        paymentDAO = new PaymentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));
            double amount = Double.parseDouble(request.getParameter("amount"));

            boolean status = paymentDAO.markVehicleAsPaid(vehicleId, amount);

            if (status) {
                response.sendRedirect(request.getContextPath()
                        + "/AdminPayments.jsp?success=Payment completed");
            } else {
                response.sendRedirect(request.getContextPath()
                        + "/AdminPayments.jsp?error=Payment failed");
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(request.getContextPath()
                    + "/AdminPayments.jsp?error=Something went wrong");
        }
    }
}