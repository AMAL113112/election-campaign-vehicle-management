<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:if test="${empty sessionScope.userId}">
    <c:redirect url="/Login.jsp"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Assigned Locations</title>

<style>

body{
    background:#111;
    color:white;
    font-family:Arial,Helvetica,sans-serif;
}

h2{
    text-align:center;
    margin-top:30px;
    color:#00c3ff;
}

.location-box{
    width:60%;
    margin:auto;
    margin-top:25px;
    background:#1c1c1c;
    padding:15px;
    border-radius:8px;
    border:1px solid #333;
}

.loc-row{
    display:flex;
    justify-content:space-between;
    align-items:center;
    padding:10px;
    border-bottom:1px solid #333;
}

.loc-btn{
    background:#00ff7f;
    color:#111;
    padding:6px 12px;
    border-radius:6px;
    text-decoration:none;
    font-weight:bold;
}

.loc-btn:hover{
    background:#00cc66;
}

.no-data{
    text-align:center;
    margin-top:30px;
    color:#ccc;
}

</style>

</head>

<body>

<h2>Your Assigned Locations</h2>

<div class="location-box">

<c:choose>

    <c:when test="${not empty locations}">

        <c:forEach var="loc" items="${locations}">

            <div class="loc-row">

                <span>
                    <b>${loc}</b>
                </span>

                <a class="loc-btn"
                   target="_blank"
                   href="https://www.google.com/maps/search/?api=1&amp;query=${loc}">
                    View on Map
                </a>

            </div>

        </c:forEach>

    </c:when>

    <c:otherwise>

        <div class="no-data">
            No pending assigned locations.
        </div>

    </c:otherwise>

</c:choose>

</div>

</body>
</html>