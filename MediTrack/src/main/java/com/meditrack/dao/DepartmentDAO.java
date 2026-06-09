package com.meditrack.dao;

import java.sql.*;
import java.util.*;
import com.meditrack.model.Department;
import com.meditrack.util.DBConnection;

public class DepartmentDAO {

    // ADD
    public void addDepartment(Department d) {

        String sql = "INSERT INTO departments(department_name, description) VALUES (?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getDepartmentName());
            ps.setString(2, d.getDescription());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GET ALL
    public List<Department> getAllDepartments() {

        List<Department> list = new ArrayList<>();

        String sql = "SELECT * FROM departments";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Department d = new Department();

                d.setId(rs.getInt("id"));
                d.setDepartmentName(rs.getString("department_name"));
                d.setDescription(rs.getString("description"));

                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // DELETE
    public void deleteDepartment(int id) {

        String sql = "DELETE FROM departments WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}