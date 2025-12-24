package com.flm.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.flm.model.User;
import com.flm.utils.Constants;
import com.flm.utils.DBConnection;

public class UserDao {

	public void saveUser(User user) {
		
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.Insert_User);
			
			statement.setString(1, user.getEmail());
			statement.setString(2, user.getPassword());
			statement.setString(3, user.getRole());
			
			statement.executeUpdate();
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	public String validateUserAndGetRole(User user) {
		
	    try {
	        Connection connection = DBConnection.getConnection();
	        PreparedStatement statement = connection.prepareStatement(Constants.Get_User);
	        statement.setString(1, user.getEmail());
	        ResultSet resultSet = statement.executeQuery();

	        String email = null;
	        String password = null;
	        String role = null;
	        
	        while (resultSet.next()) {
	            email = resultSet.getString("email");
	            password = resultSet.getString("password");
	            role = resultSet.getString("role"); 
	        }

	        if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
	            return role; 
	        }

	    } catch (ClassNotFoundException | SQLException e) {
	        e.printStackTrace();
	    }
	    return null; 
	}

}
