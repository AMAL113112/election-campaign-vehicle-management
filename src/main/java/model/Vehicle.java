package model;

import java.sql.Timestamp;

public class Vehicle {

    private int vehicleId;
    private String vehicleName;
    private String vehicleNumber;
    private String purpose;
    private int userId;
    private String username;
    private String driverName;
    private String status;
    private double costPerKm;
    private Timestamp createdAt;

    // Document fields
    private String vehiclePhoto;
    private String rcBook;
    private String insuranceCertificate;
    private String pucCertificate;
    private String drivingLicense;
    private String ownerIdProof;

    public Vehicle() {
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

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getCostPerKm() {
        return costPerKm;
    }

    public void setCostPerKm(double costPerKm) {
        this.costPerKm = costPerKm;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    // ===========================
    // Document Getters & Setters
    // ===========================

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
}