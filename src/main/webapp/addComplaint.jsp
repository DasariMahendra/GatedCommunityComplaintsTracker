<%@page import="com.flm.model.Complaint"%>
<%@page import="com.flm.dao.ComplaintDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Complaint</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(135deg, #c3ec52, #0ba29d);
        margin: 0;
        padding: 0;
    }

    h1 {
        text-align: center;
        color: #fff;
        margin-top: 30px;
    }

    form {
        background: #fff;
        max-width: 450px;
        margin: 30px auto;
        padding: 25px;
        border-radius: 12px;
        box-shadow: 0 4px 15px rgba(0,0,0,0.2);
    }

    label {
        font-weight: bold;
        display: block;
        margin-bottom: 6px;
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
        border-color: #0ba29d;
        outline: none;
        box-shadow: 0 0 8px rgba(11,162,157,0.5);
    }

    input[readonly] {
        background-color: #f5f5f5;
        color: #777;
        cursor: not-allowed;
    }

    input[type="submit"] {
        width: 100%;
        background: #0ba29d;
        color: white;
        padding: 10px;
        border: none;
        border-radius: 6px;
        font-size: 16px;
        cursor: pointer;
        transition: background 0.3s ease;
    }

    input[type="submit"]:hover {
        background: #08817b;
    }
</style>
</head>
<body>
<body>
<h1>Add Complaint Details</h1>

<form action="addComplaint" method="post">

<label>Apartment Block: </label>
<input type="text" name="apartmentBlock"><br><br>
<label>Flat Number: </label>
<input type="number" name="flatNumber"><br><br>
<label>Issue: </label>
<input type="text" name="issue"><br><br>

<label>Status: </label>
<input type="text" name="status" value="Raised" readonly><br><br>

<input type="submit" value="ADD">

</form>
</body>
</html>