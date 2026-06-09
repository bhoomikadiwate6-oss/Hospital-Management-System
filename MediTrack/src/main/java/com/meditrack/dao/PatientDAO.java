package com.meditrack.dao;

import java.sql.*;
import java.util.*;
import com.meditrack.model.Patient;
import com.meditrack.util.DBConnection;

public class PatientDAO {

    public void addPatient(Patient p) {

        String sql = "INSERT INTO patients(full_name, gender, age, phone, email, address, blood_group, disease, admission_date) VALUES (?,?,?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getFullName());
            ps.setString(2, p.getGender());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getPhone());
            ps.setString(5, p.getEmail());
            ps.setString(6, p.getAddress());
            ps.setString(7, p.getBloodGroup());
            ps.setString(8, p.getDisease());
            ps.setString(9, p.getAdmissionDate());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Patient> getAllPatients() {

        List<Patient> list = new ArrayList<>();

        String sql = "SELECT * FROM patients";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Patient p = new Patient();

                p.setId(rs.getInt("id"));
                p.setFullName(rs.getString("full_name"));
                p.setGender(rs.getString("gender"));
                p.setAge(rs.getInt("age"));
                p.setPhone(rs.getString("phone"));
                p.setEmail(rs.getString("email"));
                p.setAddress(rs.getString("address"));
                p.setBloodGroup(rs.getString("blood_group"));
                p.setDisease(rs.getString("disease"));
                p.setAdmissionDate(rs.getString("admission_date"));

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Patient getPatientById(int id) {

        Patient p = null;

        String sql = "SELECT * FROM patients WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                p = new Patient();

                p.setId(rs.getInt("id"));
                p.setFullName(rs.getString("full_name"));
                p.setGender(rs.getString("gender"));
                p.setAge(rs.getInt("age"));
                p.setPhone(rs.getString("phone"));
                p.setEmail(rs.getString("email"));
                p.setAddress(rs.getString("address"));
                p.setBloodGroup(rs.getString("blood_group"));
                p.setDisease(rs.getString("disease"));
                p.setAdmissionDate(rs.getString("admission_date"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return p;
    }

    public void updatePatient(Patient p) {

        String sql = "UPDATE patients SET full_name=?, gender=?, age=?, phone=?, email=?, address=?, blood_group=?, disease=?, admission_date=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getFullName());
            ps.setString(2, p.getGender());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getPhone());
            ps.setString(5, p.getEmail());
            ps.setString(6, p.getAddress());
            ps.setString(7, p.getBloodGroup());
            ps.setString(8, p.getDisease());
            ps.setString(9, p.getAdmissionDate());
            ps.setInt(10, p.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deletePatient(int id) {

        String sql = "DELETE FROM patients WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}