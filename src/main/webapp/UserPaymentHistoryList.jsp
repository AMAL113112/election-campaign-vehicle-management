<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:if test="${empty sessionScope.userId}">
    <c:redirect url="/Login.jsp"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Payment History</title>

<style>

body{
    background:#111;
    color:white;
    font-family:Arial,Helvetica,sans-serif;
}

h2{
    text-align:center;
    margin-top:20px;
    color:#00c3ff;
}

table{
    width:90%;
    margin:auto;
    margin-top:30px;
    border-collapse:collapse;
}

th,
td{
    padding:12px;
    border:1px solid #444;
    text-align:center;
}

th{
    background:#00c3ff;
    color:#111;
}

.paid{
    color:#00ff9d;
    font-weight:bold;
}

.pending{
    color:#ff4d4d;
    font-weight:bold;
}

.back{
    display:block;
    width:150px;
    margin:20px auto;
    padding:10px;
    text-align:center;
    text-decoration:none;
    background:#444;
    color:white;
    border-radius:6px;
}

.back:hover{
    background:#666;
}

</style>

</head>

<body>

<h2>My Payment History</h2>

<table>

<tr>
    <th>Date</th>
    <th>Vehicle</th>
    <th>KM</th>
    <th>Amount</th>
    <th>Status</th>
</tr>

<c:choose>

    <c:when test="${not empty paymentList}">

        <c:forEach var="payment" items="${paymentList}">

            <tr>

                <td>${payment.usedAt}</td>

                <td>
                    ${payment.vehicleName}
                    -
                    ${payment.vehicleNumber}
                </td>

                <td>${payment.distance}</td>

                <td>Rs. ${payment.amount}</td>

                <td class="${payment.status eq 'PAID' ? 'paid' : 'pending'}">
                    ${payment.status}
                </td>

            </tr>

        </c:forEach>

    </c:when>

    <c:otherwise>

        <tr>
            <td colspan="5" style="color:red;">
                No payments recorded yet
            </td>
        </tr>

    </c:otherwise>

</c:choose>

</table>

<a class="back"
   href="${pageContext.request.contextPath}/UserHome.jsp">
    Back
</a>

</body>
</html>