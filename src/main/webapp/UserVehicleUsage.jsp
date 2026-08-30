<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:if test="${empty sessionScope.userId}">
    <c:redirect url="/Login.jsp"/>
</c:if>

<c:if test="${empty param.vehicleId}">
    <c:redirect url="/UserVehicles.jsp"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Vehicle Usage</title>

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
    display:flex;
    justify-content:center;
    align-items:center;
    min-height:100vh;
}

.box{
    width:350px;
    background:#1c1c1c;
    padding:30px;
    border-radius:10px;
}

h3{
    text-align:center;
    color:#00c3ff;
    margin-bottom:20px;
}

input{
    width:100%;
    padding:10px;
    margin-bottom:15px;
    border:none;
    border-radius:6px;
    outline:none;
}

button{
    width:100%;
    padding:10px;
    background:#00c3ff;
    color:#111;
    border:none;
    border-radius:6px;
    font-weight:bold;
    cursor:pointer;
    transition:.3s;
}

button:hover{
    background:#0099cc;
}

.msg{
    color:#ff4d4d;
    text-align:center;
    margin-bottom:15px;
}

.success{
    color:#00ff9d;
    text-align:center;
    margin-bottom:15px;
}

.back{
    display:block;
    text-align:center;
    margin-top:15px;
    color:#ccc;
    text-decoration:none;
}

.back:hover{
    color:white;
}

</style>

</head>
<body>

<div class="box">

    <h3>Add Vehicle Usage</h3>

    <c:if test="${not empty param.error}">
        <p class="msg">${param.error}</p>
    </c:if>

    <c:if test="${not empty param.success}">
        <p class="success">${param.success}</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/AddUsageServlet"
          method="post">

        <input
            type="hidden"
            name="vehicleId"
            value="${param.vehicleId}">

        <input
            type="text"
            name="location"
            placeholder="Location"
            required>

        <input
            type="number"
            name="distance"
            step="0.01"
            min="0.01"
            placeholder="Distance (KM)"
            required>

        <button type="submit">
            Save Usage
        </button>

    </form>

    <a class="back"
       href="${pageContext.request.contextPath}/UserVehicles.jsp">
        Back
    </a>

</div>

</body>
</html>