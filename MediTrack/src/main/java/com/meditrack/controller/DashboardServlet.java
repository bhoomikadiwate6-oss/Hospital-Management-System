package com.meditrack.controller;

import java.io.IOException;
import com.meditrack.dao.DashboardDAO;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	DashboardDAO dao;

    public void init() {
        dao = new DashboardDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setAttribute("patients", dao.getPatientCount());
        req.setAttribute("doctors", dao.getDoctorCount());
        req.setAttribute("appointments", dao.getAppointmentCount());
        req.setAttribute("revenue", dao.getTotalRevenue());
        req.setAttribute("pendingBills", dao.getPendingBills());

        req.getRequestDispatcher("views/dashboard.jsp")
           .forward(req, res);
    }
}