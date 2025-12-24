package com.flm.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.flm.model.Complaint;
import com.flm.utils.Constants;
import com.flm.utils.DBConnection;

public class ComplaintDao {

	public List<Complaint> getAllComplaints() {
		List<Complaint> complaints = new ArrayList<Complaint>();
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.Get_All_Complaints);
			ResultSet resultSet = statement.executeQuery();
		
			while(resultSet.next()) {
				
				int complaintId = resultSet.getInt(1);
				
				String name = resultSet.getString(2);
				
				String email = resultSet.getString(3);
				
				String apartmentBlock = resultSet.getString(4);
				
				int flatNumber = resultSet.getInt(5);
				
				String issue = resultSet.getString(6);
				
				String status = resultSet.getString(7);
				
				Complaint comp = new Complaint(complaintId,name,email,apartmentBlock,flatNumber,issue,status);
				complaints.add(comp);
			}
		return complaints;
		
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return complaints;
	}

	public void addComplaint(Complaint comp) {
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.Save_Complaint);
			statement.setString(1, comp.getName());
			statement.setString(2, comp.getEmail());
			statement.setString(3, comp.getApartmentBlock());
			statement.setInt(4, comp.getFlatNumber());
			statement.setString(5, comp.getIssue());
			statement.setString(6, comp.getStatus());
			statement.executeUpdate();
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public List<Complaint> getComplaintById(int complaintId) {
		List<Complaint> complaints = new ArrayList<Complaint>();
		
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.Get_Complaint);
			statement.setInt(1, complaintId);
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {	
				
				String name = resultSet.getString(2);
				
				String dbemail = resultSet.getString(3);
				
				String apartmentBlock = resultSet.getString(4);
				
				int flatNumber = resultSet.getInt(5);
				
				String issue = resultSet.getString(6);
				
				String status = resultSet.getString(7);
				
			Complaint comp = new Complaint(complaintId,name,dbemail,apartmentBlock,flatNumber,issue,status);
			complaints.add(comp);
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return complaints;
	}
	
	public Complaint getComplaintUsingId(int complaintId) {
		Complaint comp = null;
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.Get_Complaint);
			statement.setInt(1, complaintId);
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {	
				
				String name = resultSet.getString(2);
				
				String dbemail = resultSet.getString(3);
				
				String apartmentBlock = resultSet.getString(4);
				
				int flatNumber = resultSet.getInt(5);
				
				String issue = resultSet.getString(6);
				
				String status = resultSet.getString(7);
				
				comp = new Complaint(complaintId,name,dbemail,apartmentBlock,flatNumber,issue,status);
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return comp;
	}

	public void updateComplaint(Complaint comp) {
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.Update_Complaint);
			statement.setString(1, comp.getName());
			statement.setString(2, comp.getEmail());
			statement.setString(3, comp.getApartmentBlock());
			statement.setInt(4, comp.getFlatNumber());
			statement.setString(5, comp.getIssue());
			statement.setString(6, comp.getStatus());
			statement.setInt(7, comp.getComplaintId());
			
			statement.executeUpdate();
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}		
		
	}

	public void deleteComplaint(int complaintId) {
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.Delete_Complaint);
			statement.setInt(1, complaintId);
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	public void updateComplaintStatus(int complaintId, String status) {
		 try {
		        Connection connection = DBConnection.getConnection(); 
		        PreparedStatement statement = connection.prepareStatement(Constants.Update_Complaint_Status);
		        statement.setString(1, status);
		        statement.setInt(2, complaintId);
		        statement.executeUpdate();
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
	}
	
	public List<Complaint> getComplaintsByEmail(String email) {
	    List<Complaint> complaints = new ArrayList<>();
	    try {
	        Connection connection = DBConnection.getConnection();
	        PreparedStatement statement = connection.prepareStatement(Constants.get_Complaint_Email);
	        statement.setString(1, email);
	        ResultSet resultSet = statement.executeQuery();

	        while (resultSet.next()) {
	            int complaintId = resultSet.getInt("complaintId");  // assuming complaintId is PK
	            String name = resultSet.getString("name");
	            String dbEmail = resultSet.getString("email");
	            String apartmentBlock = resultSet.getString("aptBlock");
	            int flatNumber = resultSet.getInt("flatNo");
	            String issue = resultSet.getString("issue");
	            String status = resultSet.getString("status");

	            Complaint complaint = new Complaint(complaintId, name, dbEmail, apartmentBlock, flatNumber, issue, status);
	            complaints.add(complaint);
	        }

	    } catch (ClassNotFoundException | SQLException e) {
	        e.printStackTrace();
	    }
	    return complaints;
	}


}
