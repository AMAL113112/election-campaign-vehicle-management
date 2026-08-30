<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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
<title>Payments</title>

<style>
body{
    background:#111;
    color:white;
    font-family:Arial,sans-serif;
}

table{
    width:90%;
    margin:auto;
    margin-top:30px;
    border-collapse:collapse;
}

th,td{
    padding:12px;
    border:1px solid #444;
    text-align:center;
}

th{
    background:#00c3ff;
    color:#111;
}

h2{
    text-align:center;
    margin-top:20px;
    color:#00c3ff;
}

.view-btn{
    background:#ffaa00;
    padding:6px 12px;
    color:#111;
    text-decoration:none;
    border-radius:6px;
    font-weight:bold;
}

.view-btn:hover{
    background:#cc8800;
}

.history-btn{
    background:green;
    padding:6px 12px;
    color:white;
    text-decoration:none;
    border-radius:6px;
    font-weight:bold;
}

.history-btn:hover{
    background:#006400;
}

.paid{
    color:#00ff9d;
    font-weight:bold;
}

.pending{
    color:#ff4d4d;
    font-weight:bold;
}
</style>

</head>

<body>

<h2>Vehicle Payment Status</h2>

<table>

<tr>
    <th>Vehicle</th>
    <th>Number</th>
    <th>Driver</th>
    <th>Last Location</th>
    <th>Last KM</th>
    <th>Status</th>
    <th>Action</th>
</tr>

<c:choose>

    <c:when test="${not empty paymentStatusList}">

        <c:forEach var="payment" items="${paymentStatusList}">

            <tr>

                <td>${payment.vehicleName}</td>

                <td>${payment.vehicleNumber}</td>

                <td>${payment.driverName}</td>

                <td>${payment.lastLocation}</td>

                <td>${payment.lastKm}</td>

                <td>

                    <span class="${payment.status eq 'PAID' ? 'paid' : 'pending'}">
                        ${payment.status}
                    </span>

                </td>

                <td>

                    <a class="view-btn"
                       href="${pageContext.request.contextPath}/AdminPaymentDetailsServlet?vehicleId=${payment.vehicleId}">
                        View
                    </a>

                    <a class="history-btn"
                       href="${pageContext.request.contextPath}/AdminPaymentHistoryServlet?vehicleId=${payment.vehicleId}">
                        History
                    </a>

                </td>

            </tr>

        </c:forEach>

    </c:when>

    <c:otherwise>

        <tr>

            <td colspan="7" style="color:gray;">
                No usage records available yet.
            </td>

        </tr>

    </c:otherwise>

</c:choose>

</table>

</body>
</html>