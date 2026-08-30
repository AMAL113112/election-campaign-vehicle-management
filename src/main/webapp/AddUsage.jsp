<%@ page language="java" %>
<%
    if (session.getAttribute("userId") == null || !"ADMIN".equals(session.getAttribute("role"))) {
        response.sendRedirect(request.getContextPath() + "/Login.jsp");
        return;
    }
    int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Usage</title>
<style>
body {background:#111; color:#fff; font-family:Arial; display:flex; justify-content:center; align-items:center; height:100vh;}
.box {background:#1c1c1c; padding:30px; border-radius:12px; width:350px;}
input {width:100%; margin-bottom:12px; padding:10px; border:none; border-radius:6px;}
button {background:#00c3ff; color:#111; width:100%; padding:10px; border:none; font-weight:bold; cursor:pointer; border-radius:6px;}
button:hover {background:#0099cc;}
</style>
</head>
<body>

<div class="box">
    <h3 style="text-align:center; color:#00c3ff;">Add Vehicle Usage</h3>
    <form action="AddUsageServlet" method="post">
        <input type="hidden" name="vehicleId" value="<%= request.getParameter("vehicleId") %>">
        <input type="text" name="location" placeholder="Location" required>
        <input type="number" name="distance" placeholder="Distance (KM)" required>
        <button type="submit">Save</button>
    </form>
</div>

</body>
</html>