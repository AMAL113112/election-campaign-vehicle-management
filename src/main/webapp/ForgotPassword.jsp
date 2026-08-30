<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Forgot Password</title>

<style>
body{
    background:#111;
    color:white;
    font-family:Arial,sans-serif;
    text-align:center;
    margin:0;
    padding:0;
}

h2{
    margin-top:80px;
}

.box{
    width:350px;
    margin:30px auto;
    background:#1e1e1e;
    padding:25px;
    border-radius:10px;
}

input{
    width:90%;
    padding:10px;
    margin:8px 0;
    border:none;
    border-radius:6px;
    box-sizing:border-box;
}

.btn{
    width:95%;
    padding:10px;
    border:none;
    border-radius:6px;
    background:#00c3ff;
    color:#111;
    font-weight:bold;
    cursor:pointer;
}

.btn:hover{
    background:#0099cc;
}

.msg{
    color:#ff4d4d;
    font-size:14px;
    margin-bottom:15px;
}

.success{
    color:#00ff9d;
    font-size:14px;
    margin-bottom:15px;
}
</style>

</head>
<body>

<h2>Forgot Password</h2>

<div class="box">

    <c:if test="${not empty param.error}">
        <p class="msg">
            ${param.error}
        </p>
    </c:if>

    <c:if test="${not empty param.info}">
        <p class="success">
            ${param.info}
        </p>
    </c:if>

    <form action="${pageContext.request.contextPath}/ForgotPasswordServlet" method="post">

        <input
            type="text"
            name="username"
            placeholder="Enter Username"
            required>

        <input
            type="email"
            name="email"
            placeholder="Enter Registered Email"
            required>

        <button type="submit" class="btn">
            Send OTP
        </button>

    </form>

</div>

</body>
</html>