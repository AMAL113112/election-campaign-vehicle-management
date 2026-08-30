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
<title>Delete My Account</title>

<style>
body{
    background:#111;
    color:white;
    font-family:Arial, sans-serif;
    margin:0;
    padding:0;
}

.box{
    width:350px;
    margin:80px auto;
    padding:25px;
    background:#1c1c1c;
    border-radius:10px;
    text-align:center;
}

input{
    width:85%;
    padding:10px;
    margin:10px 0;
    border:none;
    border-radius:6px;
    font-size:15px;
}

button{
    background:red;
    color:white;
    padding:10px 20px;
    border:none;
    border-radius:6px;
    cursor:pointer;
    font-weight:bold;
    font-size:15px;
}

button:hover{
    background:#cc0000;
}

.back{
    display:inline-block;
    margin-top:15px;
    color:#00c3ff;
    text-decoration:none;
    font-weight:bold;
}

.error{
    color:#ff4d4d;
    font-weight:bold;
    margin-bottom:15px;
}
</style>

</head>
<body>

<div class="box">

    <h2>Delete Account</h2>

    <c:if test="${not empty param.error}">
        <p class="error">${param.error}</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/DeleteAccountServlet"
          method="post">

        <input
            type="password"
            name="password"
            placeholder="Enter Password"
            required>

        <br>

        <button type="submit">
            Delete Account
        </button>

    </form>

    <a href="DriverDashboard.jsp" class="back">
        Back
    </a>

</div>

</body>
</html>