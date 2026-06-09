<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.meditrack.model.Admin" %>

<%
    Admin admin = (Admin) session.getAttribute("admin");

    if (admin == null) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }

    // SAFE NULL HANDLING (IMPORTANT UPGRADE)
    Object p = request.getAttribute("patients");
    Object d = request.getAttribute("doctors");
    Object a = request.getAttribute("appointments");
    Object r = request.getAttribute("revenue");
    Object pb = request.getAttribute("pendingBills");

    int patients = (p != null) ? (int) p : 0;
    int doctors = (d != null) ? (int) d : 0;
    int appointments = (a != null) ? (int) a : 0;
    double revenue = (r != null) ? (double) r : 0.0;
    int pendingBills = (pb != null) ? (int) pb : 0;
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>MediTrack Dashboard</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css" rel="stylesheet">

    <style>
        body { background: #f4f6f9; }

        .sidebar {
            width: 240px;
            height: 100vh;
            position: fixed;
            background: #0d6efd;
            padding-top: 20px;
            color: white;
        }

        .sidebar h4 {
            text-align: center;
            margin-bottom: 30px;
        }

        .sidebar a {
            display: block;
            color: white;
            padding: 12px 20px;
            text-decoration: none;
        }

        .sidebar a:hover {
            background: rgba(255,255,255,0.2);
        }

        .content {
            margin-left: 250px;
            padding: 20px;
        }

        .card-box {
            border-radius: 12px;
            padding: 20px;
            color: white;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }

        .card-box h5 { font-size: 16px; }
        .card-box h3 { font-weight: bold; }
    </style>
</head>

<body>

<!-- Sidebar -->
<div class="sidebar">

    <h4><i class="bi bi-hospital"></i> MediTrack</h4>

    <a href="<%=request.getContextPath()%>/dashboard">
        <i class="bi bi-speedometer2"></i> Dashboard
    </a>

    <a href="<%=request.getContextPath()%>/patients">
        <i class="bi bi-person"></i> Patients
    </a>

    <a href="<%=request.getContextPath()%>/doctors">
        <i class="bi bi-person-badge"></i> Doctors
    </a>

    <a href="<%=request.getContextPath()%>/appointments">
        <i class="bi bi-calendar"></i> Appointments
    </a>

    <a href="<%=request.getContextPath()%>/departments">
        <i class="bi bi-building"></i> Departments
    </a>

    <a href="<%=request.getContextPath()%>/billing">
        <i class="bi bi-cash-stack"></i> Billing
    </a>

    <a href="<%=request.getContextPath()%>/logout">
        <i class="bi bi-box-arrow-right"></i> Logout
    </a>

</div>

<!-- Main Content -->
<div class="content">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h3>Welcome, <%= admin.getFullName() %></h3>
        <span class="text-muted">Admin Dashboard</span>
    </div>

    <!-- ROW 1 -->
    <div class="row g-3">

        <div class="col-md-3">
            <div class="card-box bg-primary">
                <h5>Patients</h5>
                <h3><%= patients %></h3>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card-box bg-success">
                <h5>Doctors</h5>
                <h3><%= doctors %></h3>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card-box bg-warning">
                <h5>Appointments</h5>
                <h3><%= appointments %></h3>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card-box bg-danger">
                <h5>Revenue</h5>
                <h3>₹<%= revenue %></h3>
            </div>
        </div>

    </div>

    <!-- ROW 2 (NEW UPGRADE) -->
    <div class="row g-3 mt-2">

        <div class="col-md-3">
            <div class="card-box bg-dark">
                <h5>Pending Bills</h5>
                <h3><%= pendingBills %></h3>
            </div>
        </div>

    </div>

</div>

</body>
</html>