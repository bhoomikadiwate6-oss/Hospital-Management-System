<%@ page import="java.util.*, com.meditrack.model.Department" %>

<%
List<Map<String, String>> doctors =
    (List<Map<String, String>>) request.getAttribute("doctors");

List<Department> departments =
    (List<Department>) request.getAttribute("departments");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Doctors</title>

    <style>
        body { font-family: Arial; background:#f4f6f9; }

        .container {
            margin: 20px;
            background: white;
            padding: 20px;
        }

        input, select {
            padding: 8px;
            margin: 5px;
        }

        button {
            padding: 10px;
            background: #0d6efd;
            color: white;
            border: none;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        th {
            background: #0d6efd;
            color: white;
        }

        td, th {
            padding: 10px;
            border: 1px solid #ddd;
            text-align: center;
        }
    </style>
</head>

<body>

<div class="container">

<h2>Add Doctor</h2>

<form action="<%=request.getContextPath()%>/doctors" method="post">

    <input name="fullName" placeholder="Full Name" required>
    <input name="specialization" placeholder="Specialization" required>
    <input name="phone" placeholder="Phone">
    <input name="email" placeholder="Email">

    <select name="departmentId" required>
        <option value="">Select Department</option>

        <%
        if(departments != null){
            for(Department d : departments){
        %>

        <option value="<%=d.getId()%>">
            <%=d.getDepartmentName()%>
        </option>

        <%
            }
        }
        %>

    </select>

    <input name="experience" placeholder="Experience">
    <input name="fee" placeholder="Fee">

    <button>Add Doctor</button>

</form>

<br>

<h2>Doctors List</h2>

<table>

<tr>
<th>ID</th>
<th>Name</th>
<th>Specialization</th>
<th>Phone</th>
<th>Email</th>
<th>Department</th>
<th>Exp</th>
<th>Fee</th>
<th>Action</th>
</tr>

<%
if(doctors != null){
    for(Map<String,String> d : doctors){
%>

<tr>
<td><%=d.get("id")%></td>
<td><%=d.get("full_name")%></td>
<td><%=d.get("specialization")%></td>
<td><%=d.get("phone")%></td>
<td><%=d.get("email")%></td>
<td><%=d.get("department_name")%></td>
<td><%=d.get("experience")%></td>
<td><%=d.get("consultation_fee")%></td>

<td>
<a href="<%=request.getContextPath()%>/doctors?action=delete&id=<%=d.get("id")%>"
   style="color:red;">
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