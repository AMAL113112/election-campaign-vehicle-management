package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Vehicle;
import util.DBConnection;

public class VehicleDAO {

    private static final String GET_APPROVED_VEHICLES =
            "SELECT v.vehicle_id, v.vehicle_name, v.vehicle_number, " +
            "v.purpose, u.name AS username, v.cost_per_km " +
            "FROM vehicles v " +
            "JOIN users u ON v.user_id = u.user_id " +
            "WHERE v.status = 'APPROVED'";

    private static final String GET_ALL_VEHICLES =
            "SELECT v.vehicle_id, v.vehicle_name, v.vehicle_number, " +
            "v.status, v.cost_per_km, v.created_at, " +
            "u.name AS driver_name " +
            "FROM vehicles v " +
            "JOIN users u ON v.user_id = u.user_id " +
            "ORDER BY v.created_at DESC";

    private static final String GET_USER_VEHICLES =
            "SELECT vehicle_id, vehicle_name, vehicle_number, status, " +
            "cost_per_km, purpose, created_at " +
            "FROM vehicles WHERE user_id=? " +
            "ORDER BY created_at DESC";

    private static final String GET_VEHICLE_BY_ID =
            "SELECT vehicle_id, vehicle_name, vehicle_number, cost_per_km, " +
            "status, purpose FROM vehicles WHERE vehicle_id=?";

    private static final String UPDATE_VEHICLE_RATE =
            "UPDATE vehicles SET cost_per_km=? WHERE vehicle_id=?";

    // NEW
    private static final String GET_VEHICLE_DOCUMENTS =
            "SELECT vehicle_id, vehicle_name, vehicle_number, " +
            "vehicle_photo, rc_book, insurance_certificate, " +
            "puc_certificate, driving_license, owner_id_proof " +
            "FROM vehicles WHERE vehicle_id=?";

    public List<Vehicle> getApprovedVehicles() {

        List<Vehicle> vehicles = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_APPROVED_VEHICLES);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Vehicle vehicle = new Vehicle();

                vehicle.setVehicleId(rs.getInt("vehicle_id"));
                vehicle.setVehicleName(rs.getString("vehicle_name"));
                vehicle.setVehicleNumber(rs.getString("vehicle_number"));
                vehicle.setPurpose(rs.getString("purpose"));
                vehicle.setUsername(rs.getString("username"));
                vehicle.setCostPerKm(rs.getDouble("cost_per_km"));

                vehicles.add(vehicle);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehicles;
    }

    public List<Vehicle> getAllVehicles() {

        List<Vehicle> vehicles = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ALL_VEHICLES);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Vehicle vehicle = new Vehicle();

                vehicle.setVehicleId(rs.getInt("vehicle_id"));
                vehicle.setVehicleName(rs.getString("vehicle_name"));
                vehicle.setVehicleNumber(rs.getString("vehicle_number"));
                vehicle.setDriverName(rs.getString("driver_name"));
                vehicle.setStatus(rs.getString("status"));
                vehicle.setCostPerKm(rs.getDouble("cost_per_km"));
                vehicle.setCreatedAt(rs.getTimestamp("created_at"));

                vehicles.add(vehicle);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehicles;
    }

    public List<Vehicle> getVehiclesByUserId(int userId) {

        List<Vehicle> vehicles = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_USER_VEHICLES)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Vehicle vehicle = new Vehicle();

                    vehicle.setVehicleId(rs.getInt("vehicle_id"));
                    vehicle.setVehicleName(rs.getString("vehicle_name"));
                    vehicle.setVehicleNumber(rs.getString("vehicle_number"));
                    vehicle.setStatus(rs.getString("status"));
                    vehicle.setCostPerKm(rs.getDouble("cost_per_km"));
                    vehicle.setPurpose(rs.getString("purpose"));
                    vehicle.setCreatedAt(rs.getTimestamp("created_at"));

                    vehicles.add(vehicle);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehicles;
    }

    public Vehicle getVehicleById(int vehicleId) {

        Vehicle vehicle = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_VEHICLE_BY_ID)) {

            ps.setInt(1, vehicleId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    vehicle = new Vehicle();

                    vehicle.setVehicleId(rs.getInt("vehicle_id"));
                    vehicle.setVehicleName(rs.getString("vehicle_name"));
                    vehicle.setVehicleNumber(rs.getString("vehicle_number"));
                    vehicle.setCostPerKm(rs.getDouble("cost_per_km"));
                    vehicle.setStatus(rs.getString("status"));
                    vehicle.setPurpose(rs.getString("purpose"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehicle;
    }

    public boolean updateVehicleRate(int vehicleId, double rate) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_VEHICLE_RATE)) {

            ps.setDouble(1, rate);
            ps.setInt(2, vehicleId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // ===========================
    // Get Vehicle Documents
    // ===========================
    public Vehicle getVehicleDocuments(int vehicleId) {

        Vehicle vehicle = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_VEHICLE_DOCUMENTS)) {

            ps.setInt(1, vehicleId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    vehicle = new Vehicle();

                    vehicle.setVehicleId(rs.getInt("vehicle_id"));
                    vehicle.setVehicleName(rs.getString("vehicle_name"));
                    vehicle.setVehicleNumber(rs.getString("vehicle_number"));

                    vehicle.setVehiclePhoto(rs.getString("vehicle_photo"));
                    vehicle.setRcBook(rs.getString("rc_book"));
                    vehicle.setInsuranceCertificate(rs.getString("insurance_certificate"));
                    vehicle.setPucCertificate(rs.getString("puc_certificate"));
                    vehicle.setDrivingLicense(rs.getString("driving_license"));
                    vehicle.setOwnerIdProof(rs.getString("owner_id_proof"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehicle;
    }
}