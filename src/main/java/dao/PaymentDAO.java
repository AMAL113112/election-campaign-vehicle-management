package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.PaymentDetails;
import model.PaymentHistory;
import model.PaymentStatus;
import util.DBConnection;

public class PaymentDAO {

    // Get payment details for a vehicle
    public PaymentDetails getPaymentDetails(int vehicleId) {

        PaymentDetails payment = new PaymentDetails();
        payment.setVehicleId(vehicleId);

        try (Connection con = DBConnection.getConnection()) {

            // Total Pending KM
            String sqlTotal = "SELECT IFNULL(SUM(distance),0) AS total_km "
                    + "FROM vehicle_usage "
                    + "WHERE vehicle_id=? AND payment_status='PENDING'";

            try (PreparedStatement ps = con.prepareStatement(sqlTotal)) {

                ps.setInt(1, vehicleId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        payment.setTotalPendingKm(rs.getDouble("total_km"));
                    }
                }
            }

            // Rate Per KM
            String sqlRate = "SELECT cost_per_km FROM vehicles WHERE vehicle_id=?";

            try (PreparedStatement ps = con.prepareStatement(sqlRate)) {

                ps.setInt(1, vehicleId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        payment.setRatePerKm(rs.getDouble("cost_per_km"));
                    }
                }
            }

            payment.setTotalAmount(
                    payment.getTotalPendingKm() * payment.getRatePerKm());

            // Last Pending Usage
            String sqlLast = "SELECT used_at, location, distance "
                    + "FROM vehicle_usage "
                    + "WHERE vehicle_id=? "
                    + "AND payment_status='PENDING' "
                    + "ORDER BY used_at DESC LIMIT 1";

            try (PreparedStatement ps = con.prepareStatement(sqlLast)) {

                ps.setInt(1, vehicleId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        payment.setLastUsageDate(rs.getTimestamp("used_at"));
                        payment.setLastLocation(rs.getString("location"));
                        payment.setLastTripKm(rs.getDouble("distance"));
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return payment;
    }

    // Get payment history
    public List<PaymentHistory> getPaymentHistory(int vehicleId) {

        List<PaymentHistory> historyList = new ArrayList<>();

        String sql = "SELECT usage_id, used_at, distance, "
                + "(SELECT cost_per_km FROM vehicles "
                + "WHERE vehicle_id = vu.vehicle_id) AS rate "
                + "FROM vehicle_usage vu "
                + "WHERE vehicle_id=? "
                + "AND payment_status='PAID' "
                + "ORDER BY used_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    PaymentHistory history = new PaymentHistory();

                    history.setUsageId(rs.getInt("usage_id"));
                    history.setVehicleId(vehicleId);
                    history.setUsedAt(rs.getTimestamp("used_at"));
                    history.setDistance(rs.getDouble("distance"));
                    history.setRate(rs.getDouble("rate"));
                    history.setAmount(
                            history.getDistance() * history.getRate());

                    historyList.add(history);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return historyList;
    }

 // Payment status list for admin
    public List<PaymentStatus> getPaymentStatusList() {

        List<PaymentStatus> paymentStatusList = new ArrayList<>();

        String sql =
                "SELECT v.vehicle_id, "
              + "v.vehicle_name, "
              + "v.vehicle_number, "
              + "u.name AS driver_name, "
              + "vu.location AS last_location, "
              + "vu.distance AS last_km, "
              + "IFNULL(vu.payment_status,'NO USAGE') AS status "
              + "FROM vehicles v "
              + "JOIN users u ON v.user_id = u.user_id "
              + "LEFT JOIN vehicle_usage vu "
              + "ON vu.usage_id = ("
              + "SELECT MAX(usage_id) "
              + "FROM vehicle_usage "
              + "WHERE vehicle_id = v.vehicle_id"
              + ") "
              + "WHERE v.status='APPROVED' "
              + "ORDER BY v.vehicle_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                PaymentStatus paymentStatus = new PaymentStatus();

                paymentStatus.setVehicleId(rs.getInt("vehicle_id"));
                paymentStatus.setVehicleName(rs.getString("vehicle_name"));
                paymentStatus.setVehicleNumber(rs.getString("vehicle_number"));
                paymentStatus.setDriverName(rs.getString("driver_name"));

                String location = rs.getString("last_location");
                if (location == null) {
                    location = "-";
                }
                paymentStatus.setLastLocation(location);

                paymentStatus.setLastKm(rs.getDouble("last_km"));

                String status = rs.getString("status");
                if (status == null) {
                    status = "NO USAGE";
                }
                paymentStatus.setStatus(status);

                paymentStatusList.add(paymentStatus);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return paymentStatusList;
    }

    // Mark payment as PAID
    public boolean markVehicleAsPaid(int vehicleId, double amount) {

        boolean status = false;
        Connection con = null;

        try {

            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            double totalKm = 0;

            String kmSql = "SELECT IFNULL(SUM(distance),0) AS total_km "
                    + "FROM vehicle_usage "
                    + "WHERE vehicle_id=? "
                    + "AND payment_status='PENDING'";

            try (PreparedStatement ps = con.prepareStatement(kmSql)) {

                ps.setInt(1, vehicleId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        totalKm = rs.getDouble("total_km");
                    }
                }
            }

            String insertSql =
                    "INSERT INTO payments("
                    + "vehicle_id,"
                    + "total_km,"
                    + "total_amount,"
                    + "payment_status,"
                    + "paid_at,"
                    + "receipt_no"
                    + ") VALUES("
                    + "?, ?, ?, 'PAID', NOW(), ?)";

            try (PreparedStatement ps = con.prepareStatement(insertSql)) {

                ps.setInt(1, vehicleId);
                ps.setDouble(2, totalKm);
                ps.setDouble(3, amount);
                ps.setString(4, "RCPT-" + System.currentTimeMillis());

                ps.executeUpdate();
            }

            String updateSql =
                    "UPDATE vehicle_usage "
                    + "SET payment_status='PAID' "
                    + "WHERE vehicle_id=? "
                    + "AND payment_status='PENDING'";

            try (PreparedStatement ps = con.prepareStatement(updateSql)) {

                ps.setInt(1, vehicleId);

                ps.executeUpdate();
            }

            con.commit();
            status = true;

        } catch (Exception e) {

            e.printStackTrace();

            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
            }

        } finally {

            try {

                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return status;
    }
 // Delete payment
    public boolean deletePayment(int paymentId) {

        boolean status = false;

        String sql = "DELETE FROM payments WHERE payment_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, paymentId);

            status = ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return status;
    }
 // Get payment history of all vehicles for a user
    public List<PaymentHistory> getUserPaymentHistory(int userId) {

        List<PaymentHistory> historyList = new ArrayList<>();

        String sql =
                "SELECT p.vehicle_id, "
              + "p.paid_at, "
              + "p.total_km, "
              + "p.total_amount, "
              + "p.payment_status, "
              + "v.vehicle_name, "
              + "v.vehicle_number "
              + "FROM payments p "
              + "JOIN vehicles v ON p.vehicle_id = v.vehicle_id "
              + "WHERE v.user_id=? "
              + "ORDER BY p.paid_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    PaymentHistory history = new PaymentHistory();

                    history.setVehicleId(rs.getInt("vehicle_id"));
                    history.setVehicleName(rs.getString("vehicle_name"));
                    history.setVehicleNumber(rs.getString("vehicle_number"));
                    history.setUsedAt(rs.getTimestamp("paid_at"));
                    history.setDistance(rs.getDouble("total_km"));
                    history.setAmount(rs.getDouble("total_amount"));
                    history.setStatus(rs.getString("payment_status"));

                    historyList.add(history);
                }

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return historyList;
    }
}