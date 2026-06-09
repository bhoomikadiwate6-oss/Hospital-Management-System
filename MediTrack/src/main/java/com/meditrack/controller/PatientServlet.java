package com.meditrack.controller;

import java.io.IOException;
import java.util.List;

import com.meditrack.dao.PatientDAO;
import com.meditrack.model.Patient;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/patients")
public class PatientServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private PatientDAO dao;

    @Override
    public void init() {
        dao = new PatientDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // DELETE
        if ("delete".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));
            dao.deletePatient(id);

            response.sendRedirect("patients");
            return;
        }

        // EDIT PAGE
        if ("edit".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));
            Patient p = dao.getPatientById(id);

            request.setAttribute("patient", p);

            request.getRequestDispatcher("views/edit-patient.jsp")
                   .forward(request, response);
            return;
        }

        // LIST
        List<Patient> list = dao.getAllPatients();

        request.setAttribute("patients", list);
        request.getRequestDispatcher("views/patients.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Patient p = new Patient();

        String id = request.getParameter("id");

        p.setFullName(request.getParameter("fullName"));
        p.setGender(request.getParameter("gender"));
        p.setAge(Integer.parseInt(request.getParameter("age")));
        p.setPhone(request.getParameter("phone"));
        p.setEmail(request.getParameter("email"));
        p.setAddress(request.getParameter("address"));
        p.setBloodGroup(request.getParameter("bloodGroup"));
        p.setDisease(request.getParameter("disease"));
        p.setAdmissionDate(request.getParameter("admissionDate"));

        if (id == null || id.isEmpty()) {
            dao.addPatient(p);
        } else {
            p.setId(Integer.parseInt(id));
            dao.updatePatient(p);
        }

        response.sendRedirect("patients");
    }
}