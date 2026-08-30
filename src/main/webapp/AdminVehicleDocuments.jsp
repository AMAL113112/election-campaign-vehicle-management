<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Vehicle Documents</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
}

body {
	font-family: Arial, sans-serif;
	background: #111;
	color: white;
	padding: 30px;
}

h2 {
	text-align: center;
	color: #00c3ff;
	margin-bottom: 30px;
}

.back-btn {
	display: inline-block;
	margin-bottom: 25px;
	padding: 10px 20px;
	background: #00c3ff;
	color: #111;
	text-decoration: none;
	border-radius: 6px;
	font-weight: bold;
}

.gallery {
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(320px, 1fr));
	gap: 25px;
}

.card {
	background: #1b1b1b;
	border-radius: 10px;
	padding: 15px;
	text-align: center;
}

.card h3 {
	margin-bottom: 15px;
	color: #00c3ff;
}

.card img {
	width: 100%;
	height: 250px;
	object-fit: contain;
	border-radius: 8px;
	background: #222;
}
</style>

</head>
<body>

	<a href="${pageContext.request.contextPath}/AdminVehiclesServlet"
		class="back-btn"> ← Back </a>

	<h2>${vehicle.vehicleName}Documents</h2>

	<div class="gallery">

		<div class="card">
			<h3>Vehicle Photo</h3>
			<img
				src="${pageContext.request.contextPath}/uploads/${vehicle.vehiclePhoto}">
		</div>

		<div class="card">
			<h3>RC Book</h3>
			<img
				src="${pageContext.request.contextPath}/uploads/${vehicle.rcBook}">
		</div>

		<div class="card">
			<h3>Insurance Certificate</h3>
			<img
				src="${pageContext.request.contextPath}/uploads/${vehicle.insuranceCertificate}">
		</div>

		<div class="card">
			<h3>PUC Certificate</h3>
			<img
				src="${pageContext.request.contextPath}/uploads/${vehicle.pucCertificate}">
		</div>

		<div class="card">
			<h3>Driving License</h3>
			<img
				src="${pageContext.request.contextPath}/uploads/${vehicle.drivingLicense}">
		</div>

		<div class="card">
			<h3>Owner ID Proof</h3>
			<img
				src="${pageContext.request.contextPath}/uploads/${vehicle.ownerIdProof}">
		</div>

	</div>

</body>
</html>