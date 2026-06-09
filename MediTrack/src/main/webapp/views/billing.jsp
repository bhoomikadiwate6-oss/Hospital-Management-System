<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.meditrack.model.Billing" %>

<%
List<Billing> list =
    (List<Billing>) request.getAttribute("bills");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Billing</title>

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

        input, select {
            padding: 8px;
            margin: 5px;
        }

        button {
            padding: 10px;
            background: #0d6efd;
            color: white;
            border: none;
            cursor: pointer;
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

<h2>💰 Create Bill</h2>

<form action="<%=request.getContextPath()%>/billing" method="post">

    <input name="patientId" placeholder="Patient ID" required>
    <input name="amount" placeholder="Amount" required>

    <select name="status">
        <option>Paid</option>
        <option>Pending</option>
    </select>

    <input type="date" name="date" required>

    <button>Create Bill</button>

</form>

<br>

<h2>Billing Records</h2>

<table>

<tr>
<th>ID</th>
<th>Patient ID</th>
<th>Amount</th>
<th>Status</th>
<th>Date</th>
<th>Action</th>
</tr>

<%
if(list != null){
    for(Billing b : list){
%>

<tr>
<td><%=b.getId()%></td>
<td><%=b.getPatientId()%></td>
<td><%=b.getAmount()%></td>
<td><%=b.getPaymentStatus()%></td>
<td><%=b.getBillDate()%></td>

<td>
<a href="<%=request.getContextPath()%>/billing?action=delete&id=<%=b.getId()%>"
   onclick="return confirm('Delete this bill?')">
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