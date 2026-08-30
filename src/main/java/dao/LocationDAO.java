package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import util.DBConnection;

public class LocationDAO {

    public List<String> getPendingLocations(int userId) {

        List<String> locations = new ArrayList<>();

        String sql =
                "SELECT vu.location "
              + "FROM vehicle_usage vu "
              + "JOIN vehicles v ON vu.vehicle_id=v.vehicle_id "
              + "WHERE v.user_id=? "
              + "AND vu.payment_status='PENDING' "
              + "ORDER BY vu.used_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    locations.add(rs.getString("location"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return locations;
    }
}