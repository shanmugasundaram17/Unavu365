package com.unavu.model;

import java.sql.Time;
import java.sql.Timestamp;

public class User {
	private int user_id;
	private String user_name;
	private String password;
	private String email;
	private String address;
	private String phone;
	private String role;
	private Timestamp createddate;
	private Timestamp lastlogindate;
	
	public User() {
		// TODO Auto-generated constructor stub
	}

	public User(String user_name, String password, String email, String address, String phone, String role) {
		super();
		this.user_name = user_name;
		this.password = password;
		this.email = email;
		this.address = address;
		this.phone = phone;
		this.role = role;
		
	}
	public User(int user_id,String user_name, String password, String email, String address, String phone, String role,
			Timestamp createddate, Timestamp lastlogindate) {
		super();
		this.user_id=user_id;
		this.user_name = user_name;
		this.password = password;
		this.email = email;
		this.address = address;
		this.phone = phone;
		this.role = role;
		this.createddate = createddate;
		this.lastlogindate = lastlogindate;
	}
	
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	
	public int getUser_id(){
		return user_id;
	}
	
	public String getUser_name() {
		return user_name;
	}

	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public Timestamp getCreateddate() {
		return createddate;
	}

	public void setCreateddate(Timestamp createddate) {
		this.createddate = createddate;
	}

	public Timestamp getLastlogindate() {
		return lastlogindate;
	}

	public void setLastlogindate(Timestamp lastlogindate) {
		this.lastlogindate = lastlogindate;
	}

	@Override
	public String toString() {
		return "User [user_id=" + user_id + ", user_name=" + user_name + ", password=" + password + ", email=" + email
				+ ", address=" + address + ", phone=" + phone + ", role=" + role + ", createddate=" + createddate
				+ ", lastlogindate=" + lastlogindate + "]";
	}
	
	
	
}