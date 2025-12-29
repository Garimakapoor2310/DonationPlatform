package com.donationplatform.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.donationplatform.model.Cause;
import com.donationplatform.utils.DBConnection;

public class CauseDAO {

    public void addCause(Cause cause, int adminId) {
        String sql = "INSERT INTO causes (title, description, target_amount, created_by) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cause.getTitle());
            ps.setString(2, cause.getDescription());
            ps.setDouble(3, cause.getTargetAmount());
            ps.setInt(4, adminId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Cause> getAllCauses() {
        List<Cause> causes = new ArrayList<>();
        String sql = "SELECT * FROM causes";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Cause c = new Cause();
                c.setId(rs.getInt("id"));
                c.setTitle(rs.getString("title"));
                c.setDescription(rs.getString("description"));
                c.setTargetAmount(rs.getDouble("target_amount"));
                causes.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return causes;
    }
}
