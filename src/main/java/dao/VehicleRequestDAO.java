package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.VehicleRequest;
import util.DBConnection;

public class VehicleRequestDAO {

    // Insert new vehicle approval request (USER submits)
    public boolean insertVehicle(
            int userId,
            String name,
            String number,
            String purpose,
            String vehiclePhoto,
            String rcBook,
            String insuranceCertificate,
            String pucCertificate,
            String drivingLicense,
            String ownerIdProof) {

        boolean status = false;

        String sql = "INSERT INTO vehicles "
                + "(user_id, vehicle_name, vehicle_number, purpose, "
                + "vehicle_photo, rc_book, insurance_certificate, "
                + "puc_certificate, driving_license, owner_id_proof) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, name);
            ps.setString(3, number);
            ps.setString(4, purpose);
            ps.setString(5, vehiclePhoto);
            ps.setString(6, rcBook);
            ps.setString(7, insuranceCertificate);
            ps.setString(8, pucCertificate);
            ps.setString(9, drivingLicense);
            ps.setString(10, ownerIdProof);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // Update status when ADMIN approves or rejects
    public void updateStatus(int vehicleId, String status) {

        String sql = "UPDATE vehicles SET status=? WHERE vehicle_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, vehicleId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get all pending vehicle requests
    public List<VehicleRequest> getPendingVehicleRequests() {

        List<VehicleRequest> requestList = new ArrayList<>();

        String sql = "SELECT v.*, u.name, u.phone "
                   + "FROM vehicles v "
                   + "JOIN users u ON v.user_id = u.user_id "
                   + "WHERE TRIM(UPPER(v.status))='PENDING'";

        System.out.println("Executing Query:");
        System.out.println(sql);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("Found Vehicle -> ID: "
                        + rs.getInt("vehicle_id")
                        + ", Name: " + rs.getString("vehicle_name")
                        + ", Status: " + rs.getString("status"));

                VehicleRequest request = new VehicleRequest();

                request.setVehicleId(rs.getInt("vehicle_id"));
                request.setVehicleName(rs.getString("vehicle_name"));
                request.setVehicleNumber(rs.getString("vehicle_number"));
                request.setPurpose(rs.getString("purpose"));

                request.setUserName(rs.getString("name"));
                request.setPhone(rs.getString("phone"));

                request.setVehiclePhoto(rs.getString("vehicle_photo"));
                request.setRcBook(rs.getString("rc_book"));
                request.setInsuranceCertificate(rs.getString("insurance_certificate"));
                request.setPucCertificate(rs.getString("puc_certificate"));
                request.setDrivingLicense(rs.getString("driving_license"));
                request.setOwnerIdProof(rs.getString("owner_id_proof"));

                request.setStatus(rs.getString("status"));

                requestList.add(request);
            }

            System.out.println("Total Pending Requests = " + requestList.size());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return requestList;
    }
}