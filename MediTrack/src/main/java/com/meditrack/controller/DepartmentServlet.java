package com.meditrack.controller;

import java.io.IOException;
import java.util.List;

import com.meditrack.dao.DepartmentDAO;
import com.meditrack.model.Department;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/departments")
public class DepartmentServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	DepartmentDAO dao;

    public void init() {
        dao = new DepartmentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        // DELETE
        if ("delete".equals(action)) {

            int id = Integer.parseInt(req.getParameter("id"));
            dao.deleteDepartment(id);

            res.sendRedirect("departments");
            return;
        }

        // LIST
        List<Department> list = dao.getAllDepartments();

        req.setAttribute("departments", list);
        req.getRequestDispatcher("views/departments.jsp")
           .forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Department d = new Department();

        d.setDepartmentName(req.getParameter("name"));
        d.setDescription(req.getParameter("description"));

        dao.addDepartment(d);

        res.sendRedirect("departments");
    }
}