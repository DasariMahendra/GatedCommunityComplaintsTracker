package com.flm.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.flm.dao.ComplaintDao;


@WebServlet("/updatestatus")
public class UpdateStatusServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int complaintId = Integer.parseInt(request.getParameter("complaintId"));
        String status = request.getParameter("status");

        ComplaintDao complaintDao = new ComplaintDao();
        complaintDao.updateComplaintStatus(complaintId, status);

        response.sendRedirect("updateStatus.jsp");
    }
}
