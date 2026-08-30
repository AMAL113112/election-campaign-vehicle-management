<%@ page contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    session="false"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:choose>
    <c:when test="${empty pageContext.request.session or empty sessionScope.resetUserId}">
        <jsp:forward page="ForgotPassword.jsp">
            <jsp:param name="error" value="Start reset again"/>
        </jsp:forward>
    </c:when>
</c:choose>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Reset Password</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
}

body{
    background:#111;
    color:#fff;
    font-family:Arial, Helvetica, sans-serif;
    display:flex;
    justify-content:center;
    align-items:center;
    min-height:100vh;
}

.container{
    width:100%;
    display:flex;
    justify-content:center;
    align-items:center;
}

.box{
    width:360px;
    background:#1e1e1e;
    padding:30px;
    border-radius:10px;
    box-shadow:0 0 15px rgba(0,0,0,.4);
}

h2{
    text-align:center;
    margin-bottom:20px;
}

input{
    width:100%;
    padding:10px;
    margin:10px 0;
    border:none;
    border-radius:6px;
    outline:none;
}

.btn{
    width:100%;
    padding:12px;
    border:none;
    border-radius:6px;
    background:green;
    color:white;
    font-weight:bold;
    cursor:pointer;
    transition:.3s;
}

.btn:hover{
    background:#006400;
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

<div class="container">

    <div class="box">

        <h2>Reset Password</h2>

        <c:if test="${not empty param.error}">
            <p class="msg">${param.error}</p>
        </c:if>

        <c:if test="${not empty param.msg}">
            <p class="success">${param.msg}</p>
        </c:if>

        <c:if test="${not empty param.info}">
            <p class="success">${param.info}</p>
        </c:if>

        <form action="${pageContext.request.contextPath}/ResetPasswordServlet"
              method="post">

            <input
                type="text"
                name="otp"
                placeholder="Enter OTP"
                required>

            <input
                type="password"
                name="newpass"
                placeholder="New Password"
                required>

            <input
                type="password"
                name="confpass"
                placeholder="Confirm Password"
                required>

            <button type="submit" class="btn">
                Update Password
            </button>

        </form>

    </div>

</div>

</body>
</html>