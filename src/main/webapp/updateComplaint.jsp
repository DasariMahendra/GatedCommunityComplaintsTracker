<%@ page import="com.flm.dao.*,com.flm.model.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Complaint</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(135deg, #ff9a9e, #fad0c4);
        margin: 0;
        padding: 0;
    }

    h1 {
        text-align: center;
        color: #333;
        margin-top: 30px;
    }

    form {
        background: #fff;
        max-width: 500px;
        margin: 30px auto;
        padding: 25px;
        border-radius: 12px;
        box-shadow: 0 4px 15px rgba(0,0,0,0.2);
    }

    label {
        font-weight: bold;
        display: block;
        margin-bottom: 6px;
        color: #555;
    }

    input[type="text"], 
    input[type="number"] {
        width: 100%;
        padding: 10px;
        margin-bottom: 15px;
        border-radius: 6px;
        border: 1px solid #ccc;
        box-sizing: border-box;
        font-size: 14px;
    }

    input:focus {
        border-color: #ff7e67;
        outline: none;
        box-shadow: 0 0 8px rgba(255,126,103,0.5);
    }

    input[readonly] {
        background-color: #f5f5f5;
        color: #777;
        cursor: not-allowed;
    }

    input[type="submit"] {
        width: 100%;
        background: #ff7e67;
        color: white;
        padding: 10px;
        border: none;
        border-radius: 6px;
        font-size: 16px;
        cursor: pointer;
        transition: background 0.3s ease;
    }

    input[type="submit"]:hover {
        background: #e06b55;
    }
</style>
</head>
<body>
<%

int complaintId= Integer.parseInt(request.getParameter("complaintId"));
ComplaintDao complaintDao = new ComplaintDao();
Complaint comp = complaintDao.getComplaintUsingId(complaintId);

%>
<h1>Update Complaint Details</h1>
<form action="update" method="post">

<input type="hidden" name="complaintId" value="<%= comp.getComplaintId() %>"><br><br>
<label>Name: </label>
<input type="text" name="name" value="<%= comp.getName() %>" readonly><br><br>
<label>Email: </label>
<input type="text" name="email" value="<%= comp.getEmail() %>" readonly><br><br>

<label>Apartment Block: </label>
<input type="text" name="apartmentBlock" value="<%= comp.getApartmentBlock() %>" readonly><br><br>
<label>Flat Number: </label>
<input type="number" name="flatNumber" value="<%= comp.getFlatNumber() %>" readonly><br><br>
<label>Issue: </label>
<input type="text" name="issue" value="<%= comp.getIssue() %>"><br><br>

<label>Status: </label>
<input type="text" name="status" value="Raised" readonly><br><br>

<input type="submit" value="Update">
</form>
</body>
</html>