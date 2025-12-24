<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Page</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #fdf7f1;
        margin: 0;
        padding: 0;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    .container {
        background-color: #fff;
        padding: 40px;
        border-radius: 12px;
        box-shadow: 0px 4px 15px rgba(0,0,0,0.15);
        text-align: center;
        width: 350px;
    }

    .container h1 {
        color: #d35400;
        margin-bottom: 25px;
    }

    .link-btn {
        display: block;
        background-color: #e67e22;
        color: white;
        text-decoration: none;
        font-size: 16px;
        font-weight: bold;
        padding: 12px;
        margin: 12px 0;
        border-radius: 6px;
        transition: all 0.3s ease;
    }

    .link-btn:hover {
        background-color: #ca6f1e;
        transform: scale(1.05);
    }
</style>
</head>
<body>
	<div class="container">
    	<h1>Admin Dashboard</h1>
        <a class="link-btn" href="allcomplaints">View All Complaints</a>
        <a class="link-btn" href="updateStatus.jsp">Update Complaints Status</a>
    </div>
</body>
</html>
