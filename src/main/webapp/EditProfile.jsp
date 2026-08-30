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
<title>Edit Profile</title>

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
    padding:30px;
    width:350px;
    border-radius:10px;
}

h2{
    text-align:center;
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
    padding:10px;
    background:#00c3ff;
    color:#111;
    border:none;
    border-radius:6px;
    font-weight:bold;
    cursor:pointer;
}

button:hover{
    background:#0099cc;
}

a{
    display:block;
    text-align:center;
    margin-top:15px;
    color:#00c3ff;
    text-decoration:none;
}

.error{
    color:red;
    text-align:center;
    margin-bottom:10px;
}

.success{
    color:#00ff99;
    text-align:center;
    margin-bottom:10px;
}
</style>

</head>
<body>

<div class="box">

    <h2>Edit Profile</h2>

    <c:if test="${not empty param.error}">
        <div class="error">
            ${param.error}
        </div>
    </c:if>

    <c:if test="${not empty param.success}">
        <div class="success">
            ${param.success}
        </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/UpdateProfileServlet" method="post">

        <input
            type="text"
            name="name"
            value="${user.name}"
            placeholder="Full Name"
            required>

        <input
            type="text"
            name="username"
            value="${user.username}"
            placeholder="Username"
            required>

        <input
            type="email"
            name="email"
            value="${user.email}"
            placeholder="Email"
            required>

        <input
            type="password"
            name="password"
            value="${user.password}"
            placeholder="Password"
            required>

        <input
            type="text"
            name="phone"
            value="${user.phone}"
            placeholder="Phone Number"
            required>

        <button type="submit">
            Update Profile
        </button>

    </form>

    <a href="UserSettings.jsp">
        Back
    </a>

</div>

</body>
</html>