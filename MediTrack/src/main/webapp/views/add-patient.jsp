<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Patient - MediTrack</title>

    <style>

        body {
            font-family: Arial;
            background: #f4f6f9;
            margin: 0;
        }

        .header {
            background: #0d6efd;
            color: white;
            padding: 15px;
            text-align: center;
            font-size: 22px;
        }

        .container {
            width: 60%;
            margin: 30px auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 3px 10px rgba(0,0,0,0.1);
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
        }

        label {
            font-weight: bold;
            display: block;
            margin-top: 10px;
        }

        input, select, textarea {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            border: 1px solid #ccc;
            border-radius: 6px;
        }

        textarea {
            height: 70px;
            resize: none;
        }

        .btn {
            width: 100%;
            margin-top: 15px;
            padding: 10px;
            background: #0d6efd;
            color: white;
            border: none;
            border-radius: 6px;
            font-size: 16px;
            cursor: pointer;
        }

        .btn:hover {
            background: #0b5ed7;
        }

        .back {
            display: block;
            text-align: center;
            margin-top: 15px;
            text-decoration: none;
            color: #0d6efd;
        }

    </style>
</head>

<body>

<div class="header">
    MediTrack Hospital Management System
</div>

<div class="container">

    <h2>Add Patient</h2>

    <form action="../patients" method="post">

        <label>Full Name</label>
        <input type="text" name="fullName" required>

        <label>Gender</label>
        <select name="gender">
            <option>Male</option>
            <option>Female</option>
        </select>

        <label>Age</label>
        <input type="number" name="age">

        <label>Phone</label>
        <input type="text" name="phone">

        <label>Email</label>
        <input type="email" name="email">

        <label>Address</label>
        <textarea name="address"></textarea>

        <label>Blood Group</label>
        <input type="text" name="bloodGroup">

        <label>Disease</label>
        <input type="text" name="disease">

        <label>Admission Date</label>
        <input type="date" name="admissionDate">

        <button type="submit" class="btn">
            Save Patient
        </button>

    </form>

    <a href="../patients" class="back">← Back to Patients</a>

</div>

</body>
</html>