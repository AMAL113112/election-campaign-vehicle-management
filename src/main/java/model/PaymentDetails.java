package model;

import java.sql.Timestamp;

public class PaymentDetails {

    private int vehicleId;
    private Timestamp lastUsageDate;
    private String lastLocation;
    private double lastTripKm;
    private double totalPendingKm;
    private double ratePerKm;
    private double totalAmount;

    public PaymentDetails() {
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public Timestamp getLastUsageDate() {
        return lastUsageDate;
    }

    public void setLastUsageDate(Timestamp lastUsageDate) {
        this.lastUsageDate = lastUsageDate;
    }

    public String getLastLocation() {
        return lastLocation;
    }

    public void setLastLocation(String lastLocation) {
        this.lastLocation = lastLocation;
    }

    public double getLastTripKm() {
        return lastTripKm;
    }

    public void setLastTripKm(double lastTripKm) {
        this.lastTripKm = lastTripKm;
    }

    public double getTotalPendingKm() {
        return totalPendingKm;
    }

    public void setTotalPendingKm(double totalPendingKm) {
        this.totalPendingKm = totalPendingKm;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    public void setRatePerKm(double ratePerKm) {
        this.ratePerKm = ratePerKm;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}