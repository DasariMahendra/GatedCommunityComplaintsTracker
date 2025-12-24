package com.flm.model;

public class Complaint {

	private int complaintId;
	
	private String name;
	
	private String email;
	
	private String apartmentBlock;
	
	private int flatNumber;
	
	private String issue;
	
	private String status;

	public Complaint(int complaintId, String name, String email, String apartmentBlock, int flatNumber, String issue,
			String status) {
		super();
		this.complaintId = complaintId;
		this.name = name;
		this.email = email;
		this.apartmentBlock = apartmentBlock;
		this.flatNumber = flatNumber;
		this.issue = issue;
		this.status = status;
	}

	public Complaint(String name, String email, String apartmentBlock, int flatNumber, String issue, String status) {
		super();
		this.name = name;
		this.email = email;
		this.apartmentBlock = apartmentBlock;
		this.flatNumber = flatNumber;
		this.issue = issue;
		this.status = status;
	}

	public int getComplaintId() {
		return complaintId;
	}

	public void setComplaintId(int complaintId) {
		this.complaintId = complaintId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getApartmentBlock() {
		return apartmentBlock;
	}

	public void setApartmentBlock(String apartmentBlock) {
		this.apartmentBlock = apartmentBlock;
	}

	public int getFlatNumber() {
		return flatNumber;
	}

	public void setFlatNumber(int flatNumber) {
		this.flatNumber = flatNumber;
	}

	public String getIssue() {
		return issue;
	}

	public void setIssue(String issue) {
		this.issue = issue;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Complaint [name=" + name + ", email=" + email + ", apartmentBlock=" + apartmentBlock + ", flatNumber="
				+ flatNumber + ", issue=" + issue + ", status=" + status + "]";
	}
	
	
}
