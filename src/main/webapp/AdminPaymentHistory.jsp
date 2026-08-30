<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%
if (session.getAttribute("userId") == null ||
    !"ADMIN".equals(session.getAttribute("role"))) {
    response.sendRedirect(request.getContextPath() + "/Login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Payment History</title>

<style>
body {
    background: #111;
    color: white;
    font-family: Arial, sans-serif;
}

h2 {
    text-align: center;
    margin-top: 20px;
    color: #00c3ff;
}

table {
    width: 85%;
    margin: 40px auto;
    border-collapse: collapse;
}

th,
td {
    padding: 12px;
    border: 1px solid #444;
    text-align: center;
}

th {
    background: #00c3ff;
    color: #111;
}

.btn-del {
    background: #ff3333;
    padding: 6px 12px;
    border-radius: 6px;
    text-decoration: none;
    color: white;
    font-weight: bold;
}

.btn-del:hover {
    background: #cc0000;
}
</style>

</head>
<body>

<h2>Payment History</h2>

<table>

<tr>
    <th>Date</th>
    <th>Total KM</th>
    <th>Amount</th>
    <th>Status</th>
    <th>Action</th>
</tr>

<c:choose>

    <c:when test="${not empty paymentHistory}">

        <c:forEach var="history" items="${paymentHistory}">

            <tr>

                <td>${history.usedAt}</td>

                <td>${history.distance}</td>

                <td>Rs. ${history.amount}</td>

                <td style="color:lime;font-weight:bold;">
                    PAID
                </td>

                <td>

                    <a class="btn-del"
                       href="${pageContext.request.contextPath}/DeletePaidUsageServlet?usageId=${history.usageId}&vehicleId=${vehicleId}"
                       onclick="return confirm('Delete this payment history entry?');">

                        Delete

                    </a>

                </td>

            </tr>

        </c:forEach>

    </c:when>

    <c:otherwise>

        <tr>

            <td colspan="5" style="color:red;">
                No paid history yet
            </td>

        </tr>

    </c:otherwise>

</c:choose>

</table>

</body>
</html>