package com.meditrack.controller;

import java.io.IOException;

import com.meditrack.dao.AdminDAO;
import com.meditrack.model.Admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AdminDAO adminDAO;

    @Override
    public void init() {
        adminDAO = new AdminDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Admin admin = adminDAO.login(email, password);

        if (admin != null) {

            // create session
            HttpSession session = request.getSession();
            session.setAttribute("admin", admin);

            // IMPORTANT: go to servlet, NOT JSP
            response.sendRedirect("dashboard");

        } else {

            request.setAttribute("errorMessage",
                    "Invalid Email or Password!");

            request.getRequestDispatcher("index.jsp")
                   .forward(request, response);
        }
    }
}