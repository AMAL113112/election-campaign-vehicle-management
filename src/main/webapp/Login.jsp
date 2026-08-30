<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login | ECVM</title>

<style>
body{
    margin:0;
    font-family:Arial,sans-serif;
    background:#111;
    color:white;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}

.login-box{
    background:#1c1c1c;
    padding:40px;
    border-radius:10px;
    width:350px;
    box-shadow:0 0 10px #000;
}

h2{
    text-align:center;
    margin-bottom:20px;
    color:#00c3ff;
}

input{
    width:100%;
    padding:10px;
    margin:10px 0;
    border:none;
    border-radius:5px;
    box-sizing:border-box;
}

.btn{
    background:#0077ff;
    color:#fff;
    cursor:pointer;
    font-weight:bold;
}

.btn:hover{
    background:#005fcc;
}

a{
    color:#00c3ff;
    text-decoration:none;
    font-size:14px;
}

a:hover{
    text-decoration:underline;
}

.error{
    color:#ff4d4d;
    text-align:center;
    margin-bottom:15px;
}

.success{
    color:#00ff99;
    text-align:center;
    margin-bottom:15px;
}
</style>

</head>
<body>

<div class="login-box">

    <h2>Login</h2>

    <c:if test="${not empty param.error}">
        <p class="error">
            Invalid Username or Password
        </p>
    </c:if>

    <c:if test="${not empty param.success}">
        <p class="success">
            ${param.success}
        </p>
    </c:if>

    <form action="${pageContext.request.contextPath}/LoginServlet" method="post">

        <input
            type="text"
            name="username"
            placeholder="Enter Username"
            required>

        <input
            type="password"
            name="password"
            placeholder="Enter Password"
            required>

        <input
            type="submit"
            value="Login"
            class="btn">

    </form>

    <div style="text-align:center; margin-top:10px;">
        <a href="${pageContext.request.contextPath}/ForgotPassword.jsp">
            Forgot Password?
        </a>
    </div>

    <div style="text-align:center; margin-top:10px;">
        <a href="${pageContext.request.contextPath}/Register.jsp">
            Don't have an account? Sign up
        </a>
    </div>

</div>

</body>
</html>