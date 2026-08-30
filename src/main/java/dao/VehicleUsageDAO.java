package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.VehicleUsage;
import util.DBConnection;

public class VehicleUsageDAO {

    // Insert vehicle usage
    public boolean insertUsage(int vehicleId, String location, double distance) {

        boolean status = false;

        String sql = "INSERT INTO vehicle_usage(vehicle_id, location, distance, payment_status) "
                   + "VALUES (?, ?, ?, 'PENDING')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);
            ps.setString(2, location);
            ps.setDouble(3, distance);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // Get usage history for a vehicle
    public List<VehicleUsage> getUsageHistory(int vehicleId) {

        List<VehicleUsage> usageList = new ArrayList<>();

        String sql = "SELECT * FROM vehicle_usage "
                   + "WHERE vehicle_id=? "
                   + "ORDER BY used_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    VehicleUsage usage = new VehicleUsage();

                    usage.setUsageId(rs.getInt("usage_id"));
                    usage.setVehicleId(rs.getInt("vehicle_id"));
                    usage.setLocation(rs.getString("location"));
                    usage.setDistance(rs.getInt("distance"));
                    usage.setUsedAt(rs.getTimestamp("used_at"));
                    usage.setPaymentStatus(rs.getString("payment_status"));

                    usageList.add(usage);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return usageList;
    }

    // Calculate total kilometers for a vehicle
    public int getTotalKM(int vehicleId) {

        int totalKM = 0;

        String sql = "SELECT IFNULL(SUM(distance),0) AS total_km "
                   + "FROM vehicle_usage "
                   + "WHERE vehicle_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    totalKM = rs.getInt("total_km");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return totalKM;
    }

    // Get a single usage record
    public VehicleUsage getUsageById(int usageId) {

        VehicleUsage usage = null;

        String sql = "SELECT * FROM vehicle_usage WHERE usage_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, usageId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    usage = new VehicleUsage();

                    usage.setUsageId(rs.getInt("usage_id"));
                    usage.setVehicleId(rs.getInt("vehicle_id"));
                    usage.setLocation(rs.getString("location"));
                    usage.setDistance(rs.getInt("distance"));
                    usage.setUsedAt(rs.getTimestamp("used_at"));
                    usage.setPaymentStatus(rs.getString("payment_status"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return usage;
    }

    // Update usage
    public boolean updateUsage(VehicleUsage usage) {

        boolean status = false;

        String sql = "UPDATE vehicle_usage "
                   + "SET location=?, distance=? "
                   + "WHERE usage_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usage.getLocation());
            ps.setDouble(2, usage.getDistance());
            ps.setInt(3, usage.getUsageId());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}