<%@ page import="java.util.*, com.meditrack.model.Patient" %>

<%
List<Patient> list =
    (List<Patient>) request.getAttribute("patients");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Patients</title>

    <style>
        body {
            font-family: Arial;
            background: #f4f6f9;
        }

        .container {
            margin: 20px;
            background: white;
            padding: 20px;
            border-radius: 8px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th {
            background: #0d6efd;
            color: white;
            padding: 10px;
        }

        td {
            padding: 10px;
            border-bottom: 1px solid #ddd;
        }

        .btn {
            display: inline-block;
            padding: 8px 12px;
            background: #0d6efd;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }

        .action a {
            margin-right: 10px;
            text-decoration: none;
        }

        .edit {
            color: green;
        }

        .delete {
            color: red;
        }
    </style>
</head>

<body>

<div class="container">

<h2>Patients List</h2>

<!-- ADD PATIENT BUTTON -->
<a class="btn" href="<%=request.getContextPath()%>/views/add-patient.jsp">
    + Add Patient
</a>

<br><br>

<table>

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Gender</th>
    <th>Age</th>
    <th>Phone</th>
    <th>Disease</th>
    <th>Action</th>
</tr>

<%
if(list != null){
    for(Patient p : list){
%>

<tr>
    <td><%=p.getId()%></td>
    <td><%=p.getFullName()%></td>
    <td><%=p.getGender()%></td>
    <td><%=p.getAge()%></td>
    <td><%=p.getPhone()%></td>
    <td><%=p.getDisease()%></td>

    <td class="action">

        <!-- EDIT -->
        <a class="edit"
           href="<%=request.getContextPath()%>/patients?action=edit&id=<%=p.getId()%>">
            Edit
        </a>

        <!-- DELETE -->
        <a class="delete"
           href="<%=request.getContextPath()%>/patients?action=delete&id=<%=p.getId()%>"
           onclick="return confirm('Are you sure you want to delete this patient?')">
            Delete
        </a>

    </td>
</tr>

<%
    }
}
%>

</table>

</div>

</body>
</html>