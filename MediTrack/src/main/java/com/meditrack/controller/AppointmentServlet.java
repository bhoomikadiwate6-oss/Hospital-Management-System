package com.meditrack.controller;

import java.io.IOException;
import java.util.List;

import com.meditrack.dao.AppointmentDAO;
import com.meditrack.model.Appointment;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/appointments")
public class AppointmentServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	AppointmentDAO dao;

    public void init() {
        dao = new AppointmentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        // DELETE
        if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.deleteAppointment(id);
            res.sendRedirect("appointments");
            return;
        }

        // UPDATE STATUS
        if ("updateStatus".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            String status = req.getParameter("status");

            dao.updateStatus(id, status);
            res.sendRedirect("appointments");
            return;
        }

        // LIST
        List<Appointment> list = dao.getAll();
        req.setAttribute("appointments", list);

        req.getRequestDispatcher("views/appointments.jsp")
           .forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            Appointment a = new Appointment();

            a.setPatientId(Integer.parseInt(req.getParameter("patientId")));
            a.setDoctorId(Integer.parseInt(req.getParameter("doctorId")));
            a.setAppointmentDate(req.getParameter("date"));
            a.setAppointmentTime(req.getParameter("time"));
            a.setStatus("Scheduled");

            dao.addAppointment(a);

        } catch (Exception e) {
            e.printStackTrace();
        }

        res.sendRedirect("appointments");
    }
}