package com.model;

public class Data {
	private Long userId;
	private String  password;
	private String  fullName;
	private String  email;
	private String  country;
	private String  gender;
	public Data() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Data(Long userId, String password, String fullName, String email, String country, String gender) {
		super();
		this.userId = userId;
		this.password = password;
		this.fullName = fullName;
		this.email = email;
		this.country = country;
		this.gender = gender;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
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
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	@Override
	public String toString() {
		return "Data [userId=" + userId + ", password=" + password + ", fullName=" + fullName + ", email=" + email
				+ ", country=" + country + ", gender=" + gender + "]";
	}
	
}
