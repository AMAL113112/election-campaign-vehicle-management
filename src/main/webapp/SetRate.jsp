<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:if test="${empty sessionScope.userId || sessionScope.role ne 'ADMIN'}">
    <c:redirect url="/Login.jsp"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Set Cost Per KM</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
}

body{
    background:#111;
    display:flex;
    justify-content:center;
    align-items:center;
    min-height:100vh;
    font-family:Arial, Helvetica, sans-serif;
}

.box{
    width:340px;
    background:#1c1c1c;
    padding:30px;
    border-radius:10px;
    color:#fff;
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

</style>

</head>
<body>

<div class="box">

    <h3>Set Cost Per KM</h3>

    <c:if test="${not empty param.error}">
        <p class="msg">${param.error}</p>
    </c:if>

    <c:if test="${not empty param.success}">
        <p class="success">${param.success}</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/UpdateVehicleRateServlet"
          method="post">

        <input
            type="hidden"
            name="vehicleId"
            value="${param.vehicleId}">

        <input
            type="number"
            step="0.1"
            min="0"
            name="rate"
            placeholder="Enter Cost Per KM (₹)"
            required>

        <button type="submit">
            Save
        </button>

    </form>

</div>

</body>
</html>