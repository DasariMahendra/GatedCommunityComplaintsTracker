package com.flm.utils;

public class Constants {

	public static final String URL = "jdbc:mysql://localhost:3306/flm_webproject";
	public static final String UserName = "root";
	public static final String Password = "root";
	
	public static final String Insert_User ="insert into users values(?,?,?)";
	public static final String Get_User ="select * from users where email=?";
	public static final String Get_All_Complaints ="select * from complaints";
	public static final String Save_Complaint ="insert into complaints(name,email,aptBlock,flatNo,issue,status) values(?,?,?,?,?,?)";
	public static final String Get_Complaint ="select * from complaints where complaintId=?";
	public static final String Update_Complaint ="update complaints set name=?, email=?, aptBlock=?, flatNo=?, issue=?, status=? where complaintId=?";
	public static final String Delete_Complaint ="delete from complaints where complaintId=?";
	public static final String Update_Complaint_Status="update complaints set status=? where complaintId=?";
	public static final String get_Complaint_Email ="select * from complaints where email=?";
}
