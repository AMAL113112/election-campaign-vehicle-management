<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
if (session.getAttribute("userId") == null || !"ADMIN".equals(session.getAttribute("role"))) {
	response.sendRedirect(request.getContextPath() + "/Login.jsp");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
}

body {
	background: #111;
	color: white;
	font-family: Arial, sans-serif;
	min-height: 100vh;
	padding-bottom: 40px;
}

/* Title */
h1 {
	color: #00c3ff;
	text-align: center;
	margin-top: 40px;
	font-size: 48px;
}

/* Menu */
.menu {
	margin-top: 50px;
	display: flex;
	justify-content: center;
	gap: 20px;
	flex-wrap: wrap;
}

.menu a {
	display: inline-block;
	padding: 16px 28px;
	background: #00c3ff;
	color: #111;
	font-weight: bold;
	font-size: 18px;
	border-radius: 10px;
	text-decoration: none;
	transition: 0.3s;
}

.menu a:hover {
	background: #0099cc;
	transform: translateY(-3px);
}

.logout {
	background: #e53935 !important;
	color: white !important;
}

.logout:hover {
	background: #c62828 !important;
}

/* Circular Box */
.circular-box {
	width: 75%;
	margin: 60px auto;
	background: #1b1b1b;
	border: 2px solid #00c3ff;
	border-radius: 15px;
	padding: 35px;
	box-shadow: 0 0 18px rgba(0, 195, 255, 0.35);
}

.circular-box h2 {
	color: #00c3ff;
	text-align: center;
	margin-bottom: 25px;
	font-size: 34px;
}

.circular-box p {
	font-size: 19px;
	line-height: 1.7;
	margin-bottom: 20px;
	text-align: center;
}

/* Fix list alignment */
.circular-box ol {
	width: 85%;
	margin: auto;
	padding-left: 30px;
}

.circular-box li {
	font-size: 18px;
	margin-bottom: 14px;
	line-height: 1.6;
	text-align: left;
}

.warning {
	margin-top: 30px;
	color: #ff4d4d;
	font-weight: bold;
	text-align: center;
	font-size: 22px;
}
</style>
</head>

<body>

	<h1>Admin Dashboard</h1>

	<div class="menu">
		<a href="${pageContext.request.contextPath}/AdminRequestsServlet">
			Vehicle Requests </a> 
			
			<a href="${pageContext.request.contextPath}/ApprovedVehicleServlet">
			Approved Vehicles </a> 
			
			<a href="${pageContext.request.contextPath}/AdminVehiclesServlet"> All
			Vehicles </a> 
			
			<a href="${pageContext.request.contextPath}/AdminPaymentsServlet">
    		Payments </a> 
			
			<a href="${pageContext.request.contextPath}/AdminUsers.jsp">
			User Info </a> 
			
			<a href="${pageContext.request.contextPath}/LogoutServlet"
			class="logout"> Logout </a>
	</div>

	<div class="circular-box">
		<h2>Government Circular - Election Vehicle Approval Guidelines</h2>

		<p>As per the Election Commission Transport Regulation 2026, all
			admin officers must verify the following before approving a vehicle
			for election duty:</p>

		<ol>
			<li>Verify vehicle registration number and RC book validity.</li>
			<li>Ensure vehicle insurance is active and not expired.</li>
			<li>Check Pollution Certificate (PUC) validity.</li>
			<li>Confirm vehicle fitness certificate for commercial vehicles.</li>
			<li>Verify owner identity proof (Aadhaar / License).</li>
			<li>Check if driver has a valid driving license.</li>
			<li>Ensure vehicle has no pending legal violations or blacklist
				record.</li>
			<li>Inspect vehicle condition: brakes, tyres, lights, fuel
				status.</li>
			<li>Confirm seating capacity and vehicle type suitability.</li>
			<li>Approve only after all submitted documents are verified.</li>
		</ol>

		<p class="warning">Warning: Vehicles with incomplete documents
			must NOT be approved.</p>
	</div>

</body>
</html>