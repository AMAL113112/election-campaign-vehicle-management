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
<title>Vehicle Usage</title>

<style>
body{
    background:#111;
    color:#fff;
    font-family:Arial, sans-serif;
    margin:0;
    padding:20px;
}

table{
    width:80%;
    margin:20px auto;
    border-collapse:collapse;
}

th, td{
    padding:10px;
    border:1px solid #444;
    text-align:center;
}

th{
    background:#00c3ff;
    color:#111;
}

h2{
    text-align:center;
    color:#00c3ff;
    margin-top:20px;
}

h3{
    text-align:center;
    margin-top:20px;
}

.message{
    text-align:center;
    color:red;
    font-size:18px;
    margin-top:30px;
}
</style>

</head>
<body>

<c:choose>

    <c:when test="${not empty vehicle}">

        <h2>
            ${vehicle.vehicleName} - ${vehicle.vehicleNumber}
        </h2>

        <table>

            <tr>
                <th>Date &amp; Time</th>
                <th>Location</th>
                <th>Distance (KM)</th>
            </tr>

            <c:choose>

                <c:when test="${not empty usageList}">

                    <c:forEach var="usage" items="${usageList}">

                        <tr>
                            <td>${usage.usedAt}</td>
                            <td>${usage.location}</td>
                            <td>${usage.distance}</td>
                        </tr>

                    </c:forEach>

                </c:when>

                <c:otherwise>

                    <tr>
                        <td colspan="3" style="color:red;">
                            No usage history found.
                        </td>
                    </tr>

                </c:otherwise>

            </c:choose>

        </table>

        <h3>
            Total Distance: ${totalKM} KM
        </h3>

    </c:when>

    <c:otherwise>

        <div class="message">
            Vehicle not found.
        </div>

    </c:otherwise>

</c:choose>

</body>
</html>