<%@ page import="java.util.* ,com.flm.model.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update/Delete</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(135deg, #d4fc79, #96e6a1);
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
        background-color: #f2f2f2;
    }

    tr:hover {
        background-color: #e0f7e9;
        transition: 0.3s ease;
    }

    a {
        text-decoration: none;
        padding: 6px 12px;
        border-radius: 6px;
        font-size: 14px;
        color: white;
        transition: 0.3s ease;
    }

    a[href^="updateComplaint"] {
        background-color: #ff9800;
    }

    a[href^="updateComplaint"]:hover {
        background-color: #e68a00;
    }

    a[href^="delete"] {
        background-color: #f44336;
    }

    a[href^="delete"]:hover {
        background-color: #d32f2f;
    }
</style>
</head>
<body>
<h2>Welcome <%= session.getAttribute("name") %></h2>

<table border="1">
<tr>
<th>Complaint ID</th>
<th>Name</th>
<th>Email</th>
<th>ApartmentBlock</th>
<th>FlatNumber</th>
<th>Issue</th>
<th>Status</th>
<th>Update</th>
<th>Delete</th>
</tr>

<%
List<Complaint> mycompList = (List<Complaint>) request.getAttribute("mycompList");
for(Complaint comp: mycompList){
%>

<tr>
<td> <%= comp.getComplaintId() %></td>
<td> <%= comp.getName() %> </td>
<td> <%= comp.getEmail() %> </td>
<td> <%= comp.getApartmentBlock() %></td>
<td> <%= comp.getFlatNumber() %> </td>
<td> <%= comp.getIssue() %> </td>
<td> <%= comp.getStatus() %></td>
<td> <a href="updateComplaint.jsp?complaintId=<%= comp.getComplaintId() %>">Update</a>
<td> <a href="delete?complaintId=<%= comp.getComplaintId() %>">Delete</a>
</tr>

<% } %>
</table>
</body>
</html>
