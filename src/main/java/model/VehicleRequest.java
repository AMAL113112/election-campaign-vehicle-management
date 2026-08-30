package model;

public class VehicleRequest {

    private int vehicleId;

    private String vehicleName;
    private String vehicleNumber;
    private String purpose;

    private String userName;
    private String phone;

    private String vehiclePhoto;
    private String rcBook;
    private String insuranceCertificate;
    private String pucCertificate;
    private String drivingLicense;
    private String ownerIdProof;

    private String status;

    public VehicleRequest() {
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getVehiclePhoto() {
        return vehiclePhoto;
    }

    public void setVehiclePhoto(String vehiclePhoto) {
        this.vehiclePhoto = vehiclePhoto;
    }

    public String getRcBook() {
        return rcBook;
    }

    public void setRcBook(String rcBook) {
        this.rcBook = rcBook;
    }

    public String getInsuranceCertificate() {
        return insuranceCertificate;
    }

    public void setInsuranceCertificate(String insuranceCertificate) {
        this.insuranceCertificate = insuranceCertificate;
    }

    public String getPucCertificate() {
        return pucCertificate;
    }

    public void setPucCertificate(String pucCertificate) {
        this.pucCertificate = pucCertificate;
    }

    public String getDrivingLicense() {
        return drivingLicense;
    }

    public void setDrivingLicense(String drivingLicense) {
        this.drivingLicense = drivingLicense;
    }

    public String getOwnerIdProof() {
        return ownerIdProof;
    }

    public void setOwnerIdProof(String ownerIdProof) {
        this.ownerIdProof = ownerIdProof;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}