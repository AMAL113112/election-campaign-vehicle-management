<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Vehicles</title>

<style>
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    background: #111;
    color: white;
    font-family: Arial, sans-serif;
    padding: 30px;
}

h2 {
    text-align: center;
    margin-bottom: 25px;
    color: #00c3ff;
}

.back-btn {
    display: inline-block;
    margin-bottom: 20px;
    padding: 10px 20px;
    background: #00c3ff;
    color: #111;
    text-decoration: none;
    font-weight: bold;
    border-radius: 6px;
    transition: .3s;
}

.back-btn:hover {
    background: #0099cc;
}

table {
    width: 100%;
    border-collapse: collapse;
    background: #1b1b1b;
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

tr:nth-child(even) {
    background: #181818;
}

.status-approved {
    color: #00ff9d;
    font-weight: bold;
}

.status-pending {
    color: #ffaa00;
    font-weight: bold;
}

.status-rejected {
    color: #ff4d4d;
    font-weight: bold;
}

.doc-btn {
    display: inline-block;
    padding: 8px 14px;
    background: #28a745;
    color: white;
    text-decoration: none;
    border-radius: 5px;
    font-weight: bold;
    transition: .3s;
}

.doc-btn:hover {
    background: #1f8a38;
}

.delete-btn {
    display: inline-block;
    padding: 8px 16px;
    background: #e53935;
    color: white;
    text-decoration: none;
    border-radius: 5px;
    font-weight: bold;
    transition: .3s;
}

.delete-btn:hover {
    background: #c62828;
}

.no-data {
    color: red;
    font-weight: bold;
}
</style>

</head>

<body>

<a href="${pageContext.request.contextPath}/AdminDashboard.jsp"
   class="back-btn">
    ← Back to Dashboard
</a>

<h2>All Registered Vehicles</h2>

<table>

    <thead>

        <tr>
            <th>Vehicle Name</th>
            <th>Vehicle Number</th>
            <th>Driver</th>
            <th>Status</th>
            <th>Cost Per KM</th>
            <th>Registered On</th>
            <th>Documents</th>
            <th>Action</th>
        </tr>

    </thead>

    <tbody>

    <c:choose>

        <c:when test="${not empty vehicles}">

            <c:forEach var="vehicle" items="${vehicles}">

                <tr>

                    <td>${vehicle.vehicleName}</td>

                    <td>${vehicle.vehicleNumber}</td>

                    <td>${vehicle.driverName}</td>

                    <td>

                        <c:choose>

                            <c:when test="${vehicle.status eq 'APPROVED'}">
                                <span class="status-approved">
                                    ${vehicle.status}
                                </span>
                            </c:when>

                            <c:when test="${vehicle.status eq 'PENDING'}">
                                <span class="status-pending">
                                    ${vehicle.status}
                                </span>
                            </c:when>

                            <c:otherwise>
                                <span class="status-rejected">
                                    ${vehicle.status}
                                </span>
                            </c:otherwise>

                        </c:choose>

                    </td>

                    <td>₹${vehicle.costPerKm}</td>

                    <td>${vehicle.createdAt}</td>

                    <td>

                        <a class="doc-btn"
                           href="${pageContext.request.contextPath}/AdminVehicleDocumentsServlet?vehicleId=${vehicle.vehicleId}">
                            📄 View Documents
                        </a>

                    </td>

                    <td>

                        <a href="${pageContext.request.contextPath}/DeleteVehicleServlet?vehicleId=${vehicle.vehicleId}"
                           class="delete-btn"
                           onclick="return confirm('Are you sure you want to delete this vehicle?');">

                            Delete

                        </a>

                    </td>

                </tr>

            </c:forEach>

        </c:when>

        <c:otherwise>

            <tr>

                <td colspan="8" class="no-data">
                    No vehicles found.
                </td>

            </tr>

        </c:otherwise>

    </c:choose>

    </tbody>

</table>

</body>
</html>