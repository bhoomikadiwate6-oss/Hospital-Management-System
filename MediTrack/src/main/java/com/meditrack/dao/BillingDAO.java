package com.meditrack.dao;

import java.sql.*;
import java.util.*;

import com.meditrack.model.Billing;
import com.meditrack.util.DBConnection;

public class BillingDAO {

    // ✅ ADD BILL (OLD CODE KEPT)
    public void addBill(Billing b) {

        String sql =
        "INSERT INTO billing(patient_id, amount, payment_status, bill_date) VALUES (?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, b.getPatientId());
            ps.setDouble(2, b.getAmount());
            ps.setString(3, b.getPaymentStatus());
            ps.setString(4, b.getBillDate());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ GET ALL BILLS (UPDATED FOR MULTIPLE RECORDS)
    public List<Billing> getAllBills() {

        List<Billing> list = new ArrayList<>();

        // NEWEST BILL FIRST
        String sql = "SELECT * FROM billing ORDER BY id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Billing b = new Billing();

                b.setId(rs.getInt("id"));
                b.setPatientId(rs.getInt("patient_id"));
                b.setAmount(rs.getDouble("amount"));
                b.setPaymentStatus(rs.getString("payment_status"));
                b.setBillDate(rs.getString("bill_date"));

                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ✅ DELETE BILL (OLD CODE KEPT)
    public void deleteBill(int id) {

        String sql = "DELETE FROM billing WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ TOTAL REVENUE (NEW ANALYTICS FEATURE)
    public double getTotalRevenue() {

        double total = 0;

        String sql =
        "SELECT SUM(amount) FROM billing WHERE payment_status='Paid'";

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

    // ✅ PENDING BILLS COUNT (NEW)
    public int getPendingBillsCount() {

        int count = 0;

        String sql =
        "SELECT COUNT(*) FROM billing WHERE payment_status='Pending'";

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