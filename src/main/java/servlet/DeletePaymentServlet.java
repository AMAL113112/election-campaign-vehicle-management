package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.PaymentDAO;

@WebServlet("/DeletePaymentServlet")
public class DeletePaymentServlet extends HttpServlet {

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

            int paymentId = Integer.parseInt(request.getParameter("paymentId"));
            int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));

            boolean deleted = paymentDAO.deletePayment(paymentId);

            if (deleted) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/AdminPaymentHistory.jsp?vehicleId="
                        + vehicleId
                        + "&success=Payment deleted successfully");

            } else {

                response.sendRedirect(
                        request.getContextPath()
                        + "/AdminPaymentHistory.jsp?vehicleId="
                        + vehicleId
                        + "&error=Unable to delete payment");
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(
                    request.getContextPath()
                    + "/AdminPaymentHistory.jsp?error=Something went wrong");
        }
    }
}