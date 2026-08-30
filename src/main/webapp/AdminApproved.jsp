<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Approved Vehicles</title>

<style>
body {
    background: #111;
    color: white;
    font-family: Arial, sans-serif;
}

h2 {
    text-align: center;
    color: #00c3ff;
}

table {
    width: 92%;
    margin: 25px auto;
    border-collapse: collapse;
}

th,
td {
    padding: 10px;
    border: 1px solid #444;
    text-align: center;
}

th {
    background: #00c3ff;
    color: #111;
}

.btn-rate,
.btn-add,
.btn-view {
    display: inline-block;
    padding: 6px 12px;
    border-radius: 6px;
    text-decoration: none;
    color: black;
    font-weight: bold;
    margin: 3px;
}

.btn-rate,
.btn-view {
    background: #ffcc00;
}

.btn-rate:hover,
.btn-view:hover {
    background: #ccaa00;
}

.btn-add {
    background: #00ff9d;
}

.btn-add:hover {
    background: #00c57a;
}
</style>

</head>

<body>

<h2>Approved Vehicles</h2>

<table>

    <tr>
        <th>Vehicle</th>
        <th>Number</th>
        <th>Purpose</th>
        <th>User</th>
        <th>Cost/KM</th>
        <th>Track Usage</th>
    </tr>

    <c:choose>

        <c:when test="${not empty vehicles}">

            <c:forEach var="vehicle" items="${vehicles}">

                <tr>

                    <td>${vehicle.vehicleName}</td>

                    <td>${vehicle.vehicleNumber}</td>

                    <td>${vehicle.purpose}</td>

                    <td>${vehicle.username}</td>

                    <td>
                        Rs. ${vehicle.costPerKm}
                        <br><br>

                        <a class="btn-rate"
                           href="${pageContext.request.contextPath}/SetRate.jsp?vehicleId=${vehicle.vehicleId}">
                            Set Rate
                        </a>
                    </td>

                    <td>

                        <a class="btn-add"
                           href="${pageContext.request.contextPath}/AddUsage.jsp?vehicleId=${vehicle.vehicleId}">
                            Add Usage
                        </a>

                        <a class="btn-view"
   							href="${pageContext.request.contextPath}/AdminViewUsageServlet?vehicleId=${vehicle.vehicleId}">
    							View Usage
						</a>

                    </td>

                </tr>

            </c:forEach>

        </c:when>

        <c:otherwise>

            <tr>
                <td colspan="6">
                    No approved vehicles found.
                </td>
            </tr>

        </c:otherwise>

    </c:choose>

</table>

</body>
</html>