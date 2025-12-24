<%@ page import="java.util.* ,com.flm.model.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Complaints</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(135deg, #2193b0, #6dd5ed);
        margin: 0;
        padding: 0;
        color: #333;
    }

    h2 {
        text-align: center;
        color: #fff;
        margin-top: 20px;
    }

    table {
        width: 90%;
        margin: 30px auto;
        border-collapse: collapse;
        background: #fff;
        border-radius: 10px;
        overflow: hidden;
        box-shadow: 0 4px 15px rgba(0,0,0,0.2);
    }

    th, td {
        padding: 12px 15px;
        text-align: center;
    }

    th {
        background-color: #00796b;
        color: white;
        font-size: 16px;
    }

    tr:nth-child(even) {
        background-color: #f2f2f2;
    }

    tr:hover {
        background-color: #e0f7fa;
        transition: background 0.3s ease;
    }

    td {
        font-size: 14px;
        color: #333;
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
</tr>

<%
List<Complaint> compList = (List<Complaint>) request.getAttribute("compList");
for(Complaint comp: compList){
%>

<tr>

<td> <%= comp.getComplaintId() %></td>
<td> <%= comp.getName() %> </td>
<td> <%= comp.getEmail() %> </td>
<td> <%= comp.getApartmentBlock() %></td>
<td> <%= comp.getFlatNumber() %> </td>
<td> <%= comp.getIssue() %> </td>
<td> <%= comp.getStatus() %></td>
</tr>

<% } %>

</table>
</body>
</html>