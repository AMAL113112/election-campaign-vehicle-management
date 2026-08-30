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
<title>Vehicle Payment Details</title>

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

.container {
    width: 50%;
    margin: 30px auto;
}

table {
    width: 100%;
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

.btn {
    padding: 6px 15px;
    border-radius: 6px;
    text-decoration: none;
    font-weight: bold;
    display: inline-block;
    margin: 0 4px;
}

.btn-pay {
    background: lime;
    color: #111;
}

.btn-pay:hover {
    background: #00b300;
}

.btn-reset {
    background: red;
    color: white;
}

.btn-reset:hover {
    background: #b30000;
}

.btn-history {
    background: green;
    color: white;
}

.btn-history:hover {
    background: #004d00;
}

.info-box {
    text-align: center;
    margin-top: 10px;
    color: #ffcc00;
}
</style>

</head>
<body>

<h2>Vehicle Payment Details</h2>

<div class="container">

<table>

<tr>
    <th>Last Usage Date</th>
    <td>
        <c:choose>
            <c:when test="${not empty payment.lastUsageDate}">
                ${payment.lastUsageDate}
            </c:when>
            <c:otherwise>
                -
            </c:otherwise>
        </c:choose>
    </td>
</tr>

<tr>
    <th>Last Location</th>
    <td>${payment.lastLocation}</td>
</tr>

<tr>
    <th>Last Trip KM</th>
    <td>${payment.lastTripKm}</td>
</tr>

<tr>
    <th>Total Pending KM</th>
    <td>${payment.totalPendingKm}</td>
</tr>

<tr>
    <th>Rate per KM</th>
    <td>Rs. ${payment.ratePerKm}</td>
</tr>

<tr>
    <th>Amount to Pay</th>
    <td>Rs. ${payment.totalAmount}</td>
</tr>

<tr>
    <th>Actions</th>

    <td>

        <a class="btn btn-pay"
           href="${pageContext.request.contextPath}/MarkPaidServlet?vehicleId=${payment.vehicleId}&amount=${payment.totalAmount}">
            Mark Paid
        </a>

        <a class="btn btn-reset"
           href="${pageContext.request.contextPath}/ResetPaymentServlet?vehicleId=${payment.vehicleId}">
            Reset
        </a>

        <a class="btn btn-history"
           href="${pageContext.request.contextPath}/AdminPaymentHistoryServlet?vehicleId=${payment.vehicleId}">
            History
        </a>

    </td>

</tr>

</table>

<c:if test="${payment.totalPendingKm == 0}">
    <div class="info-box">
        No pending usage for this vehicle right now.
    </div>
</c:if>

</div>

</body>
</html>