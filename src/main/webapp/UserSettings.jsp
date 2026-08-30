<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:if test="${empty sessionScope.userId}">
    <c:redirect url="/Login.jsp"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Settings</title>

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

.box{
    width:350px;
    padding:30px;
    background:#1c1c1c;
    border-radius:10px;
    text-align:center;
    box-shadow:0 0 15px rgba(0,0,0,.4);
}

h2{
    margin-bottom:25px;
    color:#00c3ff;
}

.btn{
    display:block;
    width:100%;
    padding:12px;
    margin:15px 0;
    background:#00c3ff;
    color:#111;
    text-decoration:none;
    font-weight:bold;
    border-radius:6px;
    transition:.3s;
}

.btn:hover{
    background:#0099cc;
}

.delete{
    display:block;
    margin-top:20px;
    color:#ff4d4d;
    font-weight:bold;
    text-decoration:none;
}

.delete:hover{
    color:#ff1a1a;
}

.back{
    display:block;
    margin-top:20px;
    color:#00c3ff;
    text-decoration:none;
}

.back:hover{
    text-decoration:underline;
}

</style>

</head>

<body>

<div class="box">

    <h2>Settings</h2>

    <a class="btn"
       href="${pageContext.request.contextPath}/EditProfile.jsp">
        Edit Profile
    </a>

    <a class="delete"
       href="${pageContext.request.contextPath}/DeleteAccount.jsp">
        Delete My Account
    </a>

    <a class="back"
       href="${pageContext.request.contextPath}/UserHome.jsp">
        Back to Dashboard
    </a>

</div>

</body>
</html>