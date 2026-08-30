<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:if test="${empty sessionScope.userId}">
    <c:redirect url="/Login.jsp"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Vehicles</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
}

body{
    background:#111;
    color:white;
    font-family:Arial, Helvetica, sans-serif;
    text-align:center;
}

h2{
    color:#00c3ff;
    margin-top:40px;
}

table{
    width:80%;
    margin:40px auto;
    border-collapse:collapse;
}

th,
td{
    padding:12px;
    border:1px solid #444;
}

th{
    background:#00c3ff;
    color:#111;
}

.back-btn{
    display:inline-block;
    margin-top:20px;
    padding:10px 20px;
    background:#ffaa00;
    color:#111;
    text-decoration:none;
    border-radius:6px;
    font-weight:bold;
}

.back-btn:hover{
    background:#cc8800;
}

.approved{
    color:lime;
    font-weight:bold;
}

.pending{
    color:yellow;
    font-weight:bold;
}

.rejected{
    color:red;
    font-weight:bold;
}

</style>

</head>

<body>

<h2>My Vehicles</h2>

<table>

<tr>
    <th>Vehicle</th>
    <th>Number</th>
    <th>Status</th>
</tr>

<c:choose>

    <c:when test="${not empty vehicleList}">

        <c:forEach var="vehicle" items="${vehicleList}">

            <tr>

                <td>${vehicle.vehicleName}</td>

                <td>${vehicle.vehicleNumber}</td>

                <td>

                    <c:choose>

                        <c:when test="${vehicle.status eq 'APPROVED'}">
                            <span class="approved">${vehicle.status}</span>
                        </c:when>

                        <c:when test="${vehicle.status eq 'PENDING'}">
                            <span class="pending">${vehicle.status}</span>
                        </c:when>

                        <c:when test="${vehicle.status eq 'REJECTED'}">
                            <span class="rejected">${vehicle.status}</span>
                        </c:when>

                        <c:otherwise>
                            ${vehicle.status}
                        </c:otherwise>

                    </c:choose>

                </td>

            </tr>

        </c:forEach>

    </c:when>

    <c:otherwise>

        <tr>
            <td colspan="3" style="color:red;">
                No Vehicles Found
            </td>
        </tr>

    </c:otherwise>

</c:choose>

</table>

<a class="back-btn"
   href="${pageContext.request.contextPath}/UserHome.jsp">
    Back to Dashboard
</a>

</body>
</html>