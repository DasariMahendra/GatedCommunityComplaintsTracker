package com.flm.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.flm.dao.ComplaintDao;
import com.flm.model.Complaint;


@WebServlet("/addComplaint")
public class AddComplaintServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		String name = (String) session.getAttribute("name");
		String email = (String) session.getAttribute("email");

		String apartmentBlock = request.getParameter("apartmentBlock");
		int flatNumber = Integer.parseInt(request.getParameter("flatNumber"));
		String issue = request.getParameter("issue");
		
		String status = "Raised";
		
		Complaint comp = new Complaint(name,email,apartmentBlock,flatNumber,issue,status);
		ComplaintDao complaintDao = new ComplaintDao();
		complaintDao.addComplaint(comp);
		
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("resident.jsp");
		requestDispatcher.forward(request, response);
	}

}
