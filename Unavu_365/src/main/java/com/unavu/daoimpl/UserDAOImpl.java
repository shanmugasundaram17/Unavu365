package com.unavu.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.util.DBconnection;
import com.unavu.dao.UserDAO;
import com.unavu.model.User;

public class UserDAOImpl implements UserDAO {

	private static final String INSERT_USER = "INSERT INTO `user`(`user_name`,`password`,`email`,`address`,`phone`,`role`,`createddate`,`lastlogindate`) "
			+ "VALUES (?,?,?,?,?,?,?,?)";
	private static final String GET_USER_FROM_ID = "SELECT * FROM user WHERE user_id = ? ";
	private static final String UPDATE_USER = "UPDATE `user` SET `user_name` = ? , `password` = ? ,`email` = ? ,`address` = ? ,`phone` = ? "
			+ "WHERE `user_id` = ?";
	private static final String GET_ALL_USER ="SELECT * FROM `user`";
	private static final String DELETE_USER = "DELETE from `user` WHERE `user_id` = ?";
	@Override
	public int addUser(User user) {
		int addDetails = 0;
		
		try (Connection connection = DBconnection.getConnection();
				PreparedStatement pstmt = connection.prepareStatement(INSERT_USER);){
			
			pstmt.setString(1, user.getUser_name());
			pstmt.setString(2,user.getPassword());
			pstmt.setString(3,user.getEmail());
			pstmt.setString(4, user.getAddress());
			pstmt.setString(5,user.getPhone());
			pstmt.setString(6,user.getRole());
			
			pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			
			addDetails = pstmt.executeUpdate();	
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return addDetails;
	}
	
	
	@Override
	public User getUser(int user_Id) {
		User user=null; 
		
		try (Connection connection = DBconnection.getConnection();
			PreparedStatement pstmt = connection.prepareStatement(GET_USER_FROM_ID);){
			
			
			pstmt.setInt(1, user_Id);
			 
			ResultSet res = pstmt.executeQuery();			
			
			 while (res.next()) {
				int user_id =res.getInt("user_id");
				 String user_name = res.getString("user_name");
				 String password = res.getString("password");
				 String email = res.getString("email");
				 String address = res.getString("address");
				 String phone = res.getString("phone");
				 String role = res.getString("role");
				 Timestamp createddate = res.getTimestamp("createddate");
				 Timestamp lastlogindate = res.getTimestamp("lastlogindate");
				 user = new User(user_id, user_name, password, email, address, phone, role, createddate, lastlogindate);
			 }
			
			 
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return user;
	}
	@Override
	public void updateUser(User user) {
		try (Connection connection = DBconnection.getConnection();
				PreparedStatement pstmt = connection.prepareStatement(UPDATE_USER);){
				pstmt.setString(1, user.getUser_name());
				pstmt.setString(2, user.getPassword());
				pstmt.setString(3, user.getEmail());
				pstmt.setString(4, user.getAddress());
				pstmt.setString(5, user.getPhone());
				pstmt.setInt(6,user.getUser_id());
				
				int res = pstmt.executeUpdate();
				System.out.println(res);
				
				
				
				 
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			
		
	}
	@Override
	public void deleteUser(int user_id) {
		try (Connection connection = DBconnection.getConnection();
				PreparedStatement pstmt = connection.prepareStatement(DELETE_USER);){
			
			
				pstmt.setInt(1, user_id);
				int res = pstmt.executeUpdate();
				
				
				
				 
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
	}
	@Override
	public List<User> getAllUsers() {
		List<User> listOfUser  = new ArrayList<User>();
		try (Connection connection = DBconnection.getConnection();
				PreparedStatement pstmt = connection.prepareStatement(GET_ALL_USER);){
			
			
			ResultSet res = pstmt.executeQuery();
			while (res.next()) {
				int user_id =res.getInt("user_id");
				 String user_name = res.getString("user_name");
				 String password = res.getString("password");
				 String email = res.getString("email");
				 String address = res.getString("address");
				 String phone = res.getString("phone");
				 String role = res.getString("role");
				 Timestamp createddate = res.getTimestamp("createddate");
				 Timestamp lastlogindate = res.getTimestamp("lastlogindate");
				 User user = new User(user_id, user_name, password, email, address, phone, role, createddate, lastlogindate);
				 
				 listOfUser.add(user);
			 }
			 
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return listOfUser;
	}
	@Override
	public User getUserByEmailAndPassword(String email, String password) {

	    User user = null;

	    String sql = "SELECT * FROM user WHERE email=? AND password=?";

	    try (Connection con = DBconnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, email);
	        ps.setString(2, password);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            user = new User();
	            user.setUser_id(rs.getInt("user_id"));
	            user.setUser_name(rs.getString("user_name"));
	            user.setEmail(rs.getString("email"));
	            user.setPassword(rs.getString("password"));
	            user.setAddress(rs.getString("address"));
	            user.setPhone(rs.getString("phone"));
	            user.setRole(rs.getString("role"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return user;
	}
}
	