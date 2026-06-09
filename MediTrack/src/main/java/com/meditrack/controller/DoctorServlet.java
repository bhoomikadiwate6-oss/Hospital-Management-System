package com.meditrack.controller;

import java.io.IOException;
import java.util.*;

import com.meditrack.dao.DoctorDAO;
import com.meditrack.dao.DepartmentDAO;
import com.meditrack.model.Department;
import com.meditrack.model.Doctor;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/doctors")
public class DoctorServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	DoctorDAO doctorDAO;
    DepartmentDAO deptDAO;

    public void init() {
        doctorDAO = new DoctorDAO();
        deptDAO = new DepartmentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("delete".equals(action)) {

            int id = Integer.parseInt(req.getParameter("id"));
            doctorDAO.deleteDoctor(id);

            res.sendRedirect("doctors");
            return;
        }

        List<Map<String, String>> doctors = doctorDAO.getAllDoctors();
        List<Department> departments = deptDAO.getAllDepartments();

        req.setAttribute("doctors", doctors);
        req.setAttribute("departments", departments);

        req.getRequestDispatcher("views/doctors.jsp")
           .forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Doctor d = new Doctor();

        d.setFullName(req.getParameter("fullName"));
        d.setSpecialization(req.getParameter("specialization"));
        d.setPhone(req.getParameter("phone"));
        d.setEmail(req.getParameter("email"));
        d.setDepartmentId(Integer.parseInt(req.getParameter("departmentId")));
        d.setExperience(Integer.parseInt(req.getParameter("experience")));
        d.setConsultationFee(Double.parseDouble(req.getParameter("fee")));

        doctorDAO.addDoctor(d);

        res.sendRedirect("doctors");
    }
}