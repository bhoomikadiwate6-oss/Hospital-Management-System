<%@ page import="com.meditrack.model.Patient" %>

<%
Patient p = (Patient) request.getAttribute("patient");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Patient</title>

    <style>
        body {
            font-family: Arial;
            background: #f4f6f9;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 400px;
            margin: 50px auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #0d6efd;
        }

        input {
            width: 100%;
            padding: 10px;
            margin: 8px 0;
            border: 1px solid #ccc;
            border-radius: 6px;
            outline: none;
        }

        input:focus {
            border-color: #0d6efd;
        }

        button {
            width: 100%;
            padding: 10px;
            background: #0d6efd;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 16px;
            margin-top: 10px;
        }

        button:hover {
            background: #0b5ed7;
        }
    </style>
</head>

<body>

<div class="container">

<h2>Edit Patient</h2>

<form action="<%=request.getContextPath()%>/patients" method="post">

    <input type="hidden" name="id" value="<%=p.getId()%>">

    <input name="fullName" placeholder="Full Name" value="<%=p.getFullName()%>">

    <input name="gender" placeholder="Gender" value="<%=p.getGender()%>">

    <input name="age" placeholder="Age" value="<%=p.getAge()%>">

    <input name="phone" placeholder="Phone" value="<%=p.getPhone()%>">

    <input name="email" placeholder="Email" value="<%=p.getEmail()%>">

    <input name="address" placeholder="Address" value="<%=p.getAddress()%>">

    <input name="bloodGroup" placeholder="Blood Group" value="<%=p.getBloodGroup()%>">

    <input name="disease" placeholder="Disease" value="<%=p.getDisease()%>">

    <input name="admissionDate" placeholder="Admission Date" value="<%=p.getAdmissionDate()%>">

    <button type="submit">Update Patient</button>

</form>

</div>

</body>
</html>