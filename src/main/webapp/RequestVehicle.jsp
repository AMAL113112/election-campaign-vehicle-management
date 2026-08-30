<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:if test="${empty sessionScope.userId}">
    <c:redirect url="/Login.jsp"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Vehicle Approval Request</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
}

body{
    background:#111;
    color:#fff;
    font-family:Arial,Helvetica,sans-serif;
    display:flex;
    justify-content:center;
    align-items:center;
    min-height:100vh;
    padding:40px 0;
}

.box{
    width:650px;
    background:#1c1c1c;
    padding:40px;
    border-radius:15px;
    box-shadow:0 0 18px rgba(0,195,255,.25);
}

h2{
    text-align:center;
    color:#00c3ff;
    margin-bottom:30px;
    font-size:34px;
}

label{
    display:block;
    margin-bottom:6px;
    margin-top:18px;
    font-weight:bold;
    color:#ddd;
}

input[type=text]{
    width:100%;
    padding:13px;
    border:none;
    border-radius:8px;
    font-size:16px;
    outline:none;
    box-sizing:border-box;
}

.file-wrapper{
    position:relative;
}

input[type=file]{
    width:100%;
    padding:10px;
    background:#fff;
    border-radius:8px;
    cursor:pointer;
    color:#000;
}

input[type=file]::file-selector-button{
    background:#00c3ff;
    color:#111;
    border:none;
    padding:8px 16px;
    border-radius:6px;
    cursor:pointer;
    font-weight:bold;
    margin-right:12px;
}

input[type=file]::file-selector-button:hover{
    background:#0099cc;
}

.tick{
    position:absolute;
    right:18px;
    top:50%;
    transform:translateY(-50%);
    font-size:24px;
    color:#00ff66;
    font-weight:bold;
    display:none;
}

.button{
    width:100%;
    margin-top:35px;
    padding:14px;
    border:none;
    border-radius:8px;
    background:#00c3ff;
    color:#111;
    font-size:18px;
    font-weight:bold;
    cursor:pointer;
    transition:.3s;
}

.button:hover{
    background:#0099cc;
}

.note{
    margin-top:25px;
    color:#ffb74d;
    font-size:14px;
    line-height:1.7;
}

.success{
    color:#00ff99;
    text-align:center;
    margin-bottom:20px;
}

.error{
    color:#ff5252;
    text-align:center;
    margin-bottom:20px;
}

</style>

</head>

<body>

<div class="box">

<h2>Submit Vehicle for Approval</h2>

<c:if test="${not empty param.success}">
    <div class="success">
        ${param.success}
    </div>
</c:if>

<c:if test="${not empty param.error}">
    <div class="error">
        ${param.error}
    </div>
</c:if>

<form action="${pageContext.request.contextPath}/RequestVehicleServlet"
      method="post"
      enctype="multipart/form-data">

    <label>Vehicle Name</label>
    <input
        type="text"
        name="vehicleName"
        placeholder="Enter Vehicle Name"
        required>

    <label>Vehicle Number</label>
    <input
        type="text"
        name="vehicleNumber"
        placeholder="Enter Vehicle Number"
        required>

    <label>Purpose (Optional)</label>
    <input
        type="text"
        name="purpose"
        placeholder="Election Duty / Polling Staff Transport">

    <label>Vehicle Photo (Front View)</label>
    <div class="file-wrapper">
        <input
            type="file"
            name="vehiclePhoto"
            accept="image/*"
            onchange="showTick(this,'tick1')"
            required>
        <span class="tick" id="tick1">✔</span>
    </div>

    <label>Registration Certificate (RC Book)</label>
    <div class="file-wrapper">
        <input
            type="file"
            name="rcBook"
            accept=".pdf,.jpg,.jpeg,.png"
            onchange="showTick(this,'tick2')"
            required>
        <span class="tick" id="tick2">✔</span>
    </div>

    <label>Insurance Certificate</label>
    <div class="file-wrapper">
        <input
            type="file"
            name="insuranceCertificate"
            accept=".pdf,.jpg,.jpeg,.png"
            onchange="showTick(this,'tick3')"
            required>
        <span class="tick" id="tick3">✔</span>
    </div>

    <label>Pollution Under Control (PUC) Certificate</label>
    <div class="file-wrapper">
        <input
            type="file"
            name="pucCertificate"
            accept=".pdf,.jpg,.jpeg,.png"
            onchange="showTick(this,'tick4')"
            required>
        <span class="tick" id="tick4">✔</span>
    </div>

    <label>Driver's License</label>
    <div class="file-wrapper">
        <input
            type="file"
            name="drivingLicense"
            accept=".pdf,.jpg,.jpeg,.png"
            onchange="showTick(this,'tick5')"
            required>
        <span class="tick" id="tick5">✔</span>
    </div>

    <label>Owner Identity Proof (Aadhaar / Driving License)</label>
    <div class="file-wrapper">
        <input
            type="file"
            name="ownerIdProof"
            accept=".pdf,.jpg,.jpeg,.png"
            onchange="showTick(this,'tick6')"
            required>
        <span class="tick" id="tick6">✔</span>
    </div>

    <input
        type="submit"
        value="Submit Vehicle Request"
        class="button">

</form>

<div class="note">
    <strong>Note:</strong>
    Upload clear and valid documents. Your request will remain
    <strong>Pending</strong> until it is verified and approved by the
    Election Administration.
</div>

</div>

<script>

function showTick(input, tickId){

    const tick = document.getElementById(tickId);

    if(input.files.length > 0){
        tick.style.display = "block";
    }else{
        tick.style.display = "none";
    }

}

</script>

</body>
</html>