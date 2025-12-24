package com.flm.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import com.flm.dao.ComplaintDao;
import com.flm.model.Complaint;


@WebServlet("/mycomplaints")
public class MyComplaintsServletUD extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ComplaintDao complaintDao = new ComplaintDao();
		
		HttpSession session = request.getSession(false);
		String email = (String) session.getAttribute("email");
		
		List<Complaint> myComplaints = complaintDao.getComplaintsByEmail(email);
		request.setAttribute("mycompList", myComplaints);
		
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("updatedelete.jsp");
		requestDispatcher.forward(request, response);
	}
	

}
