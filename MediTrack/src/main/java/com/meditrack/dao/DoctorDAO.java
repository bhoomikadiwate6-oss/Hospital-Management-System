package com.meditrack.dao;

import java.sql.*;
import java.util.*;
import com.meditrack.model.Doctor;
import com.meditrack.util.DBConnection;

public class DoctorDAO {

    // ADD DOCTOR
    public void addDoctor(Doctor d) {

        String sql = "INSERT INTO doctors(full_name, specialization, phone, email, department_id, experience, consultation_fee) VALUES (?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getFullName());
            ps.setString(2, d.getSpecialization());
            ps.setString(3, d.getPhone());
            ps.setString(4, d.getEmail());
            ps.setInt(5, d.getDepartmentId());
            ps.setInt(6, d.getExperience());
            ps.setDouble(7, d.getConsultationFee());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GET ALL DOCTORS WITH DEPARTMENT NAME
    public List<Map<String, String>> getAllDoctors() {

        List<Map<String, String>> list = new ArrayList<>();

        String sql =
            "SELECT d.*, dept.department_name " +
            "FROM doctors d " +
            "LEFT JOIN departments dept ON d.department_id = dept.id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Map<String, String> m = new HashMap<>();

                m.put("id", rs.getString("id"));
                m.put("full_name", rs.getString("full_name"));
                m.put("specialization", rs.getString("specialization"));
                m.put("phone", rs.getString("phone"));
                m.put("email", rs.getString("email"));
                m.put("department_name", rs.getString("department_name"));
                m.put("experience", rs.getString("experience"));
                m.put("consultation_fee", rs.getString("consultation_fee"));

                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // DELETE DOCTOR
    public void deleteDoctor(int id) {

        String sql = "DELETE FROM doctors WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}