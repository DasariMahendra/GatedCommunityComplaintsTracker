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



@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int complaintId = Integer.parseInt(request.getParameter("complaintId"));
		ComplaintDao complaintDao = new ComplaintDao();
		complaintDao.deleteComplaint(complaintId);
		
		HttpSession session = request.getSession(false);
	    String userEmail = (String) session.getAttribute("email");
	    List<Complaint> myComplaints = complaintDao.getComplaintsByEmail(userEmail);
	    request.setAttribute("mycompList", myComplaints);
	    request.getRequestDispatcher("resident.jsp").forward(request, response);
	}


}
