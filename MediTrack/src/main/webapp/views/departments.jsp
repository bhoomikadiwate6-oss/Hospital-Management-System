<%@ page import="java.util.*, com.meditrack.model.Department" %>

<%
List<Department> list =
    (List<Department>) request.getAttribute("departments");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Departments</title>

    <style>
        body { font-family: Arial; background:#f4f6f9; }

        .container {
            margin: 20px;
            background: white;
            padding: 20px;
            border-radius: 8px;
        }

        input {
            padding: 10px;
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

        a {
            color: red;
            text-decoration: none;
        }
    </style>
</head>

<body>

<div class="container">

<h2>Add Department</h2>

<form action="<%=request.getContextPath()%>/departments" method="post">

    <input name="name" placeholder="Department Name" required>
    <input name="description" placeholder="Description" required>

    <button>Add</button>

</form>

<br>

<h2>Departments List</h2>

<table>

<tr>
<th>ID</th>
<th>Name</th>
<th>Description</th>
<th>Action</th>
</tr>

<%
if(list != null){
    for(Department d : list){
%>

<tr>
<td><%=d.getId()%></td>
<td><%=d.getDepartmentName()%></td>
<td><%=d.getDescription()%></td>

<td>
<a href="<%=request.getContextPath()%>/departments?action=delete&id=<%=d.getId()%>"
   onclick="return confirm('Delete department?')">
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