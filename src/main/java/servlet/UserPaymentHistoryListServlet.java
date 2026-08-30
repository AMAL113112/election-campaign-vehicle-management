package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.PaymentDAO;
import model.PaymentHistory;

@WebServlet("/UserPaymentHistoryListServlet")
public class UserPaymentHistoryListServlet extends HttpServlet {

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

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {

            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        List<PaymentHistory> paymentList =
                paymentDAO.getUserPaymentHistory(userId);

        request.setAttribute("paymentList", paymentList);

        request.getRequestDispatcher("/UserPaymentHistoryList.jsp")
               .forward(request, response);
    }
}