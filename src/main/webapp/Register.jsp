<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register | ECVM</title>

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

.box{
    background:#1c1c1c;
    padding:40px;
    border-radius:10px;
    width:350px;
}

h2{
    text-align:center;
    color:#00c3ff;
    margin-bottom:20px;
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
    font-size:14px;
    text-decoration:none;
}

a:hover{
    text-decoration:underline;
}

.success{
    color:#00ff9d;
    text-align:center;
    margin-bottom:15px;
}

.error{
    color:#ff4d4d;
    text-align:center;
    margin-bottom:15px;
}
</style>

</head>
<body>

<div class="box">

    <h2>Create Account</h2>

    <c:if test="${param.msg eq 'success'}">
        <p class="success">
            Registration Successful!
        </p>
    </c:if>

    <c:if test="${param.msg eq 'error'}">
        <p class="error">
            Something went wrong!
        </p>
    </c:if>

    <form action="${pageContext.request.contextPath}/RegisterServlet" method="post">

        <input
            type="text"
            name="name"
            placeholder="Full Name"
            required>

        <input
            type="text"
            name="username"
            placeholder="Username"
            required>

        <input
            type="email"
            name="email"
            placeholder="Email"
            required>

        <input
            type="password"
            name="password"
            placeholder="Password"
            required>

        <input
            type="text"
            name="phone"
            placeholder="Phone"
            required>

        <input
            type="submit"
            value="Sign Up"
            class="btn">

    </form>

    <div style="text-align:center; margin-top:10px;">
        <a href="${pageContext.request.contextPath}/Login.jsp">
            Already have an account? Login here
        </a>
    </div>

</div>

</body>
</html>