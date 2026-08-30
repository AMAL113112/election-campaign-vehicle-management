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
<title>Pending Vehicle Requests</title>

<style>
body{
    background:#111;
    color:#fff;
    font-family:Arial,Helvetica,sans-serif;
    margin:0;
}

nav{
    text-align:center;
    padding:20px;
}

nav a{
    color:#00c3ff;
    text-decoration:none;
    margin:0 18px;
    font-size:18px;
    font-weight:bold;
}

nav a:hover{
    color:#fff;
}

.logout{
    color:red;
}

h2{
    text-align:center;
    color:#00c3ff;
    margin-bottom:25px;
}

.table-container{
    width:98%;
    margin:auto;
    overflow-x:auto;
}

table{
    width:100%;
    border-collapse:collapse;
    background:#1b1b1b;
}

th{
    background:#00c3ff;
    color:#111;
    padding:14px;
    border:1px solid #444;
    white-space:nowrap;
}

td{
    padding:12px;
    border:1px solid #444;
    text-align:center;
    vertical-align:middle;
}

.vehicle-img{
    width:90px;
    height:70px;
    object-fit:cover;
    border-radius:6px;
    border:2px solid #00c3ff;
    display:block;
    margin:auto;
    margin-bottom:8px;
}

.view-btn{
    display:inline-block;
    background:#00c3ff;
    color:#111;
    padding:7px 14px;
    border-radius:6px;
    text-decoration:none;
    font-weight:bold;
}

.view-btn:hover{
    background:#0099cc;
    color:#fff;
}

.approve{
    background:#00ff99;
    color:#111;
    padding:8px 14px;
    border-radius:6px;
    text-decoration:none;
    font-weight:bold;
}

.approve:hover{
    background:#00cc7a;
}

.reject{
    background:#ff4d4d;
    color:#fff;
    padding:8px 14px;
    border-radius:6px;
    text-decoration:none;
    font-weight:bold;
    margin-left:5px;
}

.reject:hover{
    background:#d63031;
}

.no-file{
    color:#888;
    font-style:italic;
}
</style>

</head>

<body>

<nav>

    <a href="${pageContext.request.contextPath}/AdminRequestsServlet">Requests</a>

    <a href="${pageContext.request.contextPath}/ApprovedVehicleServlet">
        Approved Vehicles
    </a>

    <a href="${pageContext.request.contextPath}/AdminPaymentsServlet">
        Payments
    </a>

    <a href="${pageContext.request.contextPath}/AdminVehiclesServlet">
        All Vehicles
    </a>

    <a href="${pageContext.request.contextPath}/LogoutServlet"
       class="logout">
        Logout
    </a>

</nav>

<h2>Pending Vehicle Requests</h2>

<div class="table-container">

<table>

<tr>
    <th>Vehicle</th>
    <th>Number</th>
    <th>Purpose</th>
    <th>User</th>
    <th>Phone</th>
    <th>Vehicle Photo</th>
    <th>RC Book</th>
    <th>Insurance</th>
    <th>PUC</th>
    <th>License</th>
    <th>Owner ID</th>
    <th>Status</th>
    <th>Actions</th>
</tr>

<c:choose>

    <c:when test="${not empty requestList}">

        <c:forEach var="request" items="${requestList}">

            <tr>

                <td>${request.vehicleName}</td>

                <td>${request.vehicleNumber}</td>

                <td>${request.purpose}</td>

                <td>${request.userName}</td>

                <td>${request.phone}</td>

                <!-- Vehicle Photo -->

                <td>

                    <c:choose>

                        <c:when test="${not empty request.vehiclePhoto}">

                            <img class="vehicle-img"
                                 src="${pageContext.request.contextPath}/uploads/${request.vehiclePhoto}"
                                 alt="Vehicle Photo">

                            <a class="view-btn"
                               href="${pageContext.request.contextPath}/uploads/${request.vehiclePhoto}"
                               target="_blank">
                                View
                            </a>

                        </c:when>

                        <c:otherwise>

                            <span class="no-file">No Image</span>

                        </c:otherwise>

                    </c:choose>

                </td>

                <!-- RC Book -->

                <td>

                    <c:choose>

                        <c:when test="${not empty request.rcBook}">

                            <a class="view-btn"
                               href="${pageContext.request.contextPath}/uploads/${request.rcBook}"
                               target="_blank">
                                View
                            </a>

                        </c:when>

                        <c:otherwise>

                            <span class="no-file">No File</span>

                        </c:otherwise>

                    </c:choose>

                </td>

                <!-- Insurance -->

                <td>

                    <c:choose>

                        <c:when test="${not empty request.insuranceCertificate}">

                            <a class="view-btn"
                               href="${pageContext.request.contextPath}/uploads/${request.insuranceCertificate}"
                               target="_blank">
                                View
                            </a>

                        </c:when>

                        <c:otherwise>

                            <span class="no-file">No File</span>

                        </c:otherwise>

                    </c:choose>

                </td>

                <!-- PUC -->

                <td>

                    <c:choose>

                        <c:when test="${not empty request.pucCertificate}">

                            <a class="view-btn"
                               href="${pageContext.request.contextPath}/uploads/${request.pucCertificate}"
                               target="_blank">
                                View
                            </a>

                        </c:when>

                        <c:otherwise>

                            <span class="no-file">No File</span>

                        </c:otherwise>

                    </c:choose>

                </td>

                <!-- Driving License -->

                <td>

                    <c:choose>

                        <c:when test="${not empty request.drivingLicense}">

                            <a class="view-btn"
                               href="${pageContext.request.contextPath}/uploads/${request.drivingLicense}"
                               target="_blank">
                                View
                            </a>

                        </c:when>

                        <c:otherwise>

                            <span class="no-file">No File</span>

                        </c:otherwise>

                    </c:choose>

                </td>

                <!-- Owner ID -->

                <td>

                    <c:choose>

                        <c:when test="${not empty request.ownerIdProof}">

                            <a class="view-btn"
                               href="${pageContext.request.contextPath}/uploads/${request.ownerIdProof}"
                               target="_blank">
                                View
                            </a>

                        </c:when>

                        <c:otherwise>

                            <span class="no-file">No File</span>

                        </c:otherwise>

                    </c:choose>

                </td>

                <td>${request.status}</td>

                <td>

                    <a class="approve"
                       href="${pageContext.request.contextPath}/ApproveVehicleServlet?vehicleId=${request.vehicleId}">
                        Approve
                    </a>

                    <a class="reject"
                       href="${pageContext.request.contextPath}/RejectVehicleServlet?vehicleId=${request.vehicleId}">
                        Reject
                    </a>

                </td>

            </tr>

        </c:forEach>

    </c:when>

    <c:otherwise>

        <tr>

            <td colspan="13" style="color:gray;">
                No pending vehicle requests found.
            </td>

        </tr>

    </c:otherwise>

</c:choose>

</table>

</div>

</body>
</html>