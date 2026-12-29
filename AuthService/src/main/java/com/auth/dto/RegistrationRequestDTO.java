package com.auth.dto;

import jakarta.validation.constraints.Pattern;

public class RegistrationRequestDTO {
	
	private String fullName;
	
	private String email;
	
	@Pattern(
		    regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,20}$",
		    message = "Password must contain 8-20 characters, at least one uppercase, one lowercase, one digit, and one special character."
		)
	private String password;
	
	private String phoneNo;

	public RegistrationRequestDTO() {
		super();
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	@Override
	public String toString() {
		return "RegistrationRequestDTO [fullName=" + fullName + ", email=" + email + ", password=" + "[PROTECTED]"
				+ ", phoneNo=" + phoneNo + "]";
	}
	
	

}
