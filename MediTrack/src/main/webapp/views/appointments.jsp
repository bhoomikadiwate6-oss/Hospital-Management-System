<%@ page import="java.util.*, com.meditrack.model.Appointment" %>

<%
List<Appointment> list =
    (List<Appointment>) request.getAttribute("appointments");
%>

<!DOCTYPE html>+
<html>
<head>
    <title>Appointments</title>

    <style>
        body { font-family: Arial; background:#f4f6f9; }

        .container {
            margin: 20px;
            background: white;
            padding: 20px;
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
            text-decoration: none;
            margin: 0 5px;
        }
    </style>
</head>

<body>

<div class="container">

<h2>Book Appointment</h2>

<!-- IMPORTANT FIXED FORM -->
<form action="<%=request.getContextPath()%>/appointments" method="post">

    <input name="patientId" placeholder="Patient ID" required>
    <input name="doctorId" placeholder="Doctor ID" required>
    <input type="date" name="date" required>
    <input type="time" name="time" required>

    <button type="submit">Book</button>

</form>

<br>

<h2>Appointments List</h2>

<table>

<tr>
<th>ID</th>
<th>Patient</th>
<th>Doctor</th>
<th>Date</th>
<th>Time</th>
<th>Status</th>
<th>Actions</th>
</tr>

<%
if(list != null){
    for(Appointment a : list){
%>

<tr>
<td><%=a.getId()%></td>
<td><%=a.getPatientId()%></td>
<td><%=a.getDoctorId()%></td>
<td><%=a.getAppointmentDate()%></td>
<td><%=a.getAppointmentTime()%></td>
<td><b><%=a.getStatus()%></b></td>

<td>

    <!-- COMPLETE -->
    <a href="<%=request.getContextPath()%>/appointments?action=updateStatus&id=<%=a.getId()%>&status=Completed"
       style="color:green;">
       Complete
    </a>

    |

    <!-- CANCEL -->
    <a href="<%=request.getContextPath()%>/appointments?action=updateStatus&id=<%=a.getId()%>&status=Cancelled"
       style="color:orange;">
       Cancel
    </a>

    |

    <!-- DELETE -->
    <a href="<%=request.getContextPath()%>/appointments?action=delete&id=<%=a.getId()%>"
       style="color:red;"
       onclick="return confirm('Delete appointment?')">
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