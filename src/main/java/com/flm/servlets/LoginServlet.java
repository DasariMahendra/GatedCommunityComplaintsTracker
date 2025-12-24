package com.flm.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.flm.dao.UserDao;
import com.flm.model.User;


@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("email");
		String password = request.getParameter("password");
	
	
		User user = new User(email,password,null);
	
		UserDao userDao = new UserDao();
		
		String role = userDao.validateUserAndGetRole(user);

		if (role != null) {
		    HttpSession session = request.getSession();
		    
		    String name = email.split("@")[0];
		    
		    session.setAttribute("name", name);
		    session.setAttribute("email", email);
		    session.setAttribute("role", role);

		    RequestDispatcher requestDispatcher;
		    if ("Resident".equalsIgnoreCase(role)) {
		        requestDispatcher = request.getRequestDispatcher("resident.jsp");
		    } else if ("Admin".equalsIgnoreCase(role)) {
		        requestDispatcher = request.getRequestDispatcher("admin.jsp");
		    } else {
		        requestDispatcher = request.getRequestDispatcher("index.html");
		    }

		    requestDispatcher.forward(request, response);
		} else {
		    request.getRequestDispatcher("index.html").forward(request, response);
		}

	}

}
