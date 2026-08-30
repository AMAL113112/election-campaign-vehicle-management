<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:if test="${empty sessionScope.userId}">
    <c:redirect url="/Login.jsp"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Home</title>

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
    min-height:100vh;
    padding-bottom:40px;
}

/* Heading */

h1{
    color:#00c3ff;
    text-align:center;
    margin-top:40px;
    font-size:48px;
}

/* Navigation */

.menu{
    margin-top:50px;
    display:flex;
    justify-content:center;
    flex-wrap:wrap;
    gap:20px;
}

.menu a{
    text-decoration:none;
    background:#00c3ff;
    color:#111;
    padding:16px 28px;
    border-radius:10px;
    font-size:18px;
    font-weight:bold;
    transition:.3s;
}

.menu a:hover{
    background:#0099cc;
    transform:translateY(-3px);
}

/* Special Buttons */

.submit{
    background:#ffb000 !important;
    color:#111 !important;
}

.submit:hover{
    background:#ff9800 !important;
}

.logout{
    background:#e53935 !important;
    color:white !important;
}

.logout:hover{
    background:#c62828 !important;
}

/* Circular */

.circular-box{
    width:75%;
    margin:60px auto;
    background:#1b1b1b;
    border:2px solid #00c3ff;
    border-radius:15px;
    padding:35px;
    box-shadow:0 0 18px rgba(0,195,255,.35);
}

.circular-box h2{
    color:#00c3ff;
    text-align:center;
    font-size:34px;
    margin-bottom:25px;
}

.circular-box p{
    text-align:center;
    font-size:19px;
    line-height:1.7;
    margin-bottom:20px;
}

.circular-box ol{
    width:85%;
    margin:auto;
    padding-left:30px;
}

.circular-box li{
    font-size:18px;
    line-height:1.7;
    margin-bottom:12px;
    text-align:left;
}

.warning{
    margin-top:30px;
    color:#ff4d4d;
    font-weight:bold;
    text-align:center;
    font-size:22px;
}

</style>

</head>

<body>

<h1>
    Welcome,
    <c:choose>
        <c:when test="${not empty sessionScope.username}">
            ${sessionScope.username}
        </c:when>
        <c:otherwise>
            User
        </c:otherwise>
    </c:choose>
</h1>

<div class="menu">

    <a class="submit"
       href="${pageContext.request.contextPath}/RequestVehicle.jsp">
        Submit Vehicle for Approval
    </a>

    <a href="${pageContext.request.contextPath}/UserVehiclesServlet">
    	My Vehicles
	</a>

    <a href="${pageContext.request.contextPath}/UserPaymentHistoryListServlet">
    	Payment History
	</a>

    <a href="${pageContext.request.contextPath}/UserLocationServlet">
    	Location
	</a>

    <a href="${pageContext.request.contextPath}/UserSettings.jsp">
        Settings
    </a>

    <a href="${pageContext.request.contextPath}/LogoutServlet"
       class="logout">
        Logout
    </a>

</div>

<div class="circular-box">

    <h2>Election Commission Notice - Vehicle Owner Instructions</h2>

    <p>
        All vehicle owners participating in election duty must comply with the
        Election Commission Transport Guidelines before submitting a vehicle
        approval request.
    </p>

    <ol>

        <li>Submit a valid Registration Certificate (RC Book).</li>

        <li>Ensure the vehicle insurance remains active throughout the election period.</li>

        <li>Carry a valid Pollution Under Control (PUC) Certificate.</li>

        <li>Commercial vehicles must possess a valid Fitness Certificate.</li>

        <li>Upload the correct owner identity proof (Aadhaar or Driving License).</li>

        <li>Provide a valid driving license for the assigned driver.</li>

        <li>Ensure the vehicle is mechanically fit with working brakes, lights, tyres and horn.</li>

        <li>Do not modify vehicle information after submitting your approval request.</li>

        <li>Vehicle approval is subject to verification by the Election Administration.</li>

        <li>Only approved vehicles will be eligible for election duty payments.</li>

    </ol>

    <p class="warning">
        Notice: Submission of false documents or incorrect vehicle information
        may result in rejection of the application and legal action.
    </p>

</div>

</body>
</html>