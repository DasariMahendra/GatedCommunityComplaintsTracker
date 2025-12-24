<%@ page import="java.util.* ,com.flm.model.*, com.flm.dao.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Complaint Status</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(135deg, #e0c3fc, #8ec5fc);
        margin: 0;
        padding: 0;
    }

    h2 {
        text-align: center;
        margin-top: 20px;
        color: #333;
    }

    table {
        width: 90%;
        margin: 30px auto;
        border-collapse: collapse;
        background: white;
        border-radius: 10px;
        overflow: hidden;
        box-shadow: 0 4px 15px rgba(0,0,0,0.2);
    }

    th, td {
        padding: 12px 15px;
        text-align: center;
    }

    th {
        background-color: #4CAF50;
        color: white;
        font-weight: bold;
        text-transform: uppercase;
        letter-spacing: 1px;
    }

    tr:nth-child(even) {
        background-color: #f9f9f9;
    }

    tr:hover {
        background-color: #f1f7ff;
        transition: 0.3s ease;
    }

    select {
        padding: 6px;
        border-radius: 6px;
        border: 1px solid #ccc;
        background: #fdfdfd;
        cursor: pointer;
    }

    input[type="submit"] {
        padding: 6px 12px;
        border: none;
        border-radius: 6px;
        background-color: #4CAF50;
        color: white;
        cursor: pointer;
        transition: 0.3s ease;
    }

    input[type="submit"]:hover {
        background-color: #45a049;
    }

    form {
        display: flex;
        gap: 5px;
        justify-content: center;
        align-items: center;
    }
</style>
</head>
<body>
<%
ComplaintDao complaintDao = new ComplaintDao();
List<Complaint> complaints = complaintDao.getAllComplaints(); 
%>

<table border="1">
<tr>
<th>Complaint ID</th>
<th>Name</th>
<th>Email</th>
<th>Apartment Block</th>
<th>Flat Number</th>
<th>Issue</th>
<th>Status</th>
<th>Update Status</th>
 </tr>

<%
for(Complaint comp : complaints) {
%>
<tr>
<td><%= comp.getComplaintId() %></td>
<td><%= comp.getName() %></td>
<td><%= comp.getEmail() %></td>
<td><%= comp.getApartmentBlock() %></td>
<td><%= comp.getFlatNumber() %></td>
<td><%= comp.getIssue() %></td>
<td><%= comp.getStatus() %></td>
 <td>
<form action="updatestatus" method="post">
<input type="hidden" name="complaintId" value="<%= comp.getComplaintId() %>"/>
<select name="status">
<option value="" disabled selected>Select Status</option>
<option value="In Progress" <%= "In Progress".equals(comp.getStatus()) ? "selected" : "" %>>In Progress</option>
<option value="Resolved" <%= "Resolved".equals(comp.getStatus()) ? "selected" : "" %>>Resolved</option>
</select>
<input type="submit" value="Update"/>
</form>
</td>
</tr>
<% } %>
</table>
</body>
</html>