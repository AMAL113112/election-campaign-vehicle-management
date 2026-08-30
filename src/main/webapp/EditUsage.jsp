<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%
if (session.getAttribute("userId") == null) {
    response.sendRedirect("Login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Usage</title>

<style>
body{
    background:#111;
    color:white;
    font-family:Arial,sans-serif;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
    margin:0;
}

.box{
    background:#1c1c1c;
    padding:25px;
    border-radius:10px;
    width:350px;
}

h3{
    text-align:center;
    color:#00c3ff;
    margin-bottom:20px;
}

input{
    width:100%;
    padding:10px;
    margin-bottom:12px;
    border:none;
    border-radius:6px;
    box-sizing:border-box;
}

button{
    width:100%;
    background:#00c3ff;
    color:#111;
    padding:10px;
    border:none;
    border-radius:6px;
    font-weight:bold;
    cursor:pointer;
}

button:hover{
    background:#0099cc;
}

.error{
    color:red;
    text-align:center;
    margin-bottom:12px;
}
</style>

</head>
<body>

<div class="box">

    <h3>Edit Vehicle Usage</h3>

    <c:if test="${not empty param.error}">
        <div class="error">
            ${param.error}
        </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/UpdateUsageServlet" method="post">

        <input
            type="hidden"
            name="usageId"
            value="${usage.usageId}">

        <input
            type="hidden"
            name="vehicleId"
            value="${usage.vehicleId}">

        <input
            type="text"
            name="location"
            value="${usage.location}"
            placeholder="Location"
            required>

        <input
            type="number"
            name="distance"
            value="${usage.distance}"
            placeholder="Distance (KM)"
            min="1"
            required>

        <button type="submit">
            Update
        </button>

    </form>

</div>

</body>
</html>