package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.PaymentDAO;
import model.PaymentHistory;

@WebServlet("/AdminPaymentHistoryServlet")
public class AdminPaymentHistoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private PaymentDAO paymentDAO;

    @Override
    public void init() throws ServletException {
        paymentDAO = new PaymentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String vehicleIdParam = request.getParameter("vehicleId");

        if (vehicleIdParam == null || vehicleIdParam.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/AdminPayments.jsp");
            return;
        }

        int vehicleId = Integer.parseInt(vehicleIdParam);

        List<PaymentHistory> paymentHistory =
                paymentDAO.getPaymentHistory(vehicleId);

        request.setAttribute("paymentHistory", paymentHistory);
        request.setAttribute("vehicleId", vehicleId);

        request.getRequestDispatcher("AdminPaymentHistory.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}