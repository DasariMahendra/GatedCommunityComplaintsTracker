package com.flm.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.flm.dao.ComplaintDao;
import com.flm.model.Complaint;


@WebServlet("/allcomplaints")
public class AllComplaintServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ComplaintDao complaintDao = new ComplaintDao();
		
		List<Complaint> allComplaints = complaintDao.getAllComplaints();
		request.setAttribute("compList", allComplaints);
		
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("complaints.jsp");
		requestDispatcher.forward(request, response);
	}

}
