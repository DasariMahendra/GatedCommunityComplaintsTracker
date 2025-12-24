<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SignUp</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(135deg, #ffecd2);
        margin: 0;
        padding: 0;
    }

    h1 {
        text-align: center;
        color: black;
        margin-top: 30px;
    }

    form {
        background: #fff;
        max-width: 400px;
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

    input[type="email"], 
    input[type="text"], 
    input[type="password"], 
    select {
        width: 100%;
        padding: 10px;
        margin-bottom: 15px;
        border-radius: 6px;
        border: 1px solid #ccc;
        box-sizing: border-box;
        font-size: 14px;
    }

    input:focus, select:focus {
        border-color: #ff9966;
        outline: none;
        box-shadow: 0 0 8px rgba(255,153,102,0.5);
    }

    input[type="submit"] {
        width: 100%;
        background: #ff9966;
        color: white;
        padding: 10px;
        border: none;
        border-radius: 6px;
        font-size: 16px;
        cursor: pointer;
        transition: background 0.3s ease;
    }

    input[type="submit"]:hover {
        background: #e68a57;
    }

    p {
        text-align: center;
        margin-top: 15px;
    }

    a {
        color: black;
        text-decoration: none;
        font-weight: bold;
    }

    a:hover {
        text-decoration: underline;
    }
</style>
</head>
<body>
<h1>Signup Page</h1>
<form action="signup" method="post">

<label>Email: </label>
<input type="email" name = "email" placeholder="enter email"><br><br>
<label>Password: </label>
<input type="text" name="password" placeholder="enter password"><br><br>
<label>Confirm Password: </label>
<input type="password" name="confirm-password" placeholder="enter confirm password"><br><br>

<label>Role: </label>
    <select name="role" required>
        <option value="" disabled selected>Select Role</option>
        <option value="Resident">Resident</option>
        <option value="Admin">Admin</option>
    </select>
    <br><br>

<input type="submit" value="SignUp">

</form>
<p> Are you a Existing User? <a href="index.html">Login</a></p>
</body>
</html>