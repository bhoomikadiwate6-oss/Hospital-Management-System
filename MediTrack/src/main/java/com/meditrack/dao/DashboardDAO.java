package com.meditrack.dao;

import java.sql.*;
import com.meditrack.util.DBConnection;

public class DashboardDAO {

    public int getPatientCount() {
        return getCount("SELECT COUNT(*) FROM patients");
    }

    public int getDoctorCount() {
        return getCount("SELECT COUNT(*) FROM doctors");
    }

    public int getAppointmentCount() {
        return getCount("SELECT COUNT(*) FROM appointments");
    }

    public double getTotalRevenue() {
        double total = 0;

        String sql = "SELECT SUM(amount) FROM billing WHERE payment_status='Paid'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                total = rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }

    public int getPendingBills() {
        return getCount("SELECT COUNT(*) FROM billing WHERE payment_status='Pending'");
    }

    private int getCount(String sql) {

        int count = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
}