<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:if test="${empty sessionScope.userId}">
    <c:redirect url="/Login.jsp"/>
</c:if>

<c:if test="${empty vehicleId}">
    <c:redirect url="/UserVehicles.jsp"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Vehicle Usage Details</title>

<style>

body{
    background:#111;
    color:white;
    font-family:Arial, Helvetica, sans-serif;
}

h2{
    text-align:center;
    color:#00c3ff;
    margin:30px 0;
}

table{
    width:80%;
    margin:auto;
    border-collapse:collapse;
}

th,
td{
    border:1px solid #444;
    padding:10px;
    text-align:center;
}

th{
    background:#00c3ff;
    color:#111;
}

.btn-edit{
    background:#ffaa00;
    color:#111;
    padding:6px 12px;
    border-radius:6px;
    text-decoration:none;
    font-weight:bold;
}

.btn-edit:hover{
    background:#cc8800;
}

.btn-del{
    background:#ff3333;
    color:white;
    padding:6px 12px;
    border-radius:6px;
    text-decoration:none;
    font-weight:bold;
}

.btn-del:hover{
    background:#cc0000;
}

.no-data{
    text-align:center;
    margin-top:40px;
    color:#bbb;
}

.back{
    display:block;
    width:150px;
    margin:25px auto;
    text-align:center;
    background:#00c3ff;
    color:#111;
    text-decoration:none;
    padding:10px;
    border-radius:6px;
    font-weight:bold;
}

.back:hover{
    background:#0099cc;
}

</style>

</head>

<body>

<h2>Vehicle Usage Details</h2>

<table>

<tr>
    <th>Date &amp; Time</th>
    <th>Location</th>
    <th>Distance (KM)</th>
    <th>Action</th>
</tr>

<c:choose>

    <c:when test="${not empty usageList}">

        <c:forEach var="usage" items="${usageList}">

            <tr>

                <td>${usage.usedAt}</td>

                <td>${usage.location}</td>

                <td>${usage.distance}</td>

                <td>

                    <a class="btn-edit"
                       href="${pageContext.request.contextPath}/EditUsage.jsp?usageId=${usage.usageId}&vehicleId=${vehicleId}">
                        Edit
                    </a>

                    <a class="btn-del"
                       href="${pageContext.request.contextPath}/DeleteUsageServlet?usageId=${usage.usageId}&vehicleId=${vehicleId}"
                       onclick="return confirm('Are you sure you want to delete this entry?');">
                        Delete
                    </a>

                </td>

            </tr>

        </c:forEach>

    </c:when>

    <c:otherwise>

        <tr>
            <td colspan="4">No usage records found.</td>
        </tr>

    </c:otherwise>

</c:choose>

</table>

<a class="back"
   href="${pageContext.request.contextPath}/UserVehicles.jsp">
    Back
</a>

</body>
</html>