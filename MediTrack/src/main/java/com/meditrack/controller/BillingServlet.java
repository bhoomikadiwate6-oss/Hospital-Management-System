package com.meditrack.controller;

import java.io.IOException;
import java.util.List;

import com.meditrack.dao.BillingDAO;
import com.meditrack.model.Billing;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/billing")
public class BillingServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	BillingDAO dao;

    public void init() {
        dao = new BillingDAO();
    }

    // ✅ LOAD ALL BILLS
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        // DELETE BILL
        if ("delete".equals(action)) {

            int id = Integer.parseInt(req.getParameter("id"));

            dao.deleteBill(id);

            res.sendRedirect(req.getContextPath() + "/billing");
            return;
        }

        // LOAD ALL BILLS
        List<Billing> list = dao.getAllBills();

        req.setAttribute("bills", list);

        req.getRequestDispatcher("/views/billing.jsp")
           .forward(req, res);
    }

    // ✅ ADD NEW BILL
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Billing b = new Billing();

        b.setPatientId(
            Integer.parseInt(req.getParameter("patientId"))
        );

        b.setAmount(
            Double.parseDouble(req.getParameter("amount"))
        );

        b.setPaymentStatus(
            req.getParameter("status")
        );

        b.setBillDate(
            req.getParameter("date")
        );

        // INSERT NEW BILL
        dao.addBill(b);

        // RELOAD PAGE WITH UPDATED LIST
        res.sendRedirect(req.getContextPath() + "/billing");
    }
}