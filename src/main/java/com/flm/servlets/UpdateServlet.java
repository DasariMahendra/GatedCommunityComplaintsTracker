package com.flm.servlets;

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


@WebServlet("/update")
public class UpdateServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp);
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		int complaintId = Integer.parseInt(request.getParameter("complaintId"));
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		
		String apartmentBlock = request.getParameter("apartmentBlock");
		int flatNumber = Integer.parseInt(request.getParameter("flatNumber"));
		String issue = request.getParameter("issue");
		
		String status = "Raised";
		
		Complaint comp = new Complaint(complaintId,name,email,apartmentBlock,flatNumber,issue,status);
		ComplaintDao complaintDao = new ComplaintDao();
		complaintDao.updateComplaint(comp);
	
		HttpSession session = request.getSession(false);
	    String userEmail = (String) session.getAttribute("email");
	    List<Complaint> myComplaints = complaintDao.getComplaintsByEmail(userEmail);
	    request.setAttribute("mycompList", myComplaints);
	    request.getRequestDispatcher("resident.jsp").forward(request, response);
	}

}
