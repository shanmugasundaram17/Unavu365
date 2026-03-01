package com.unavu.dao;

import java.util.List;

import com.unavu.model.User;


public interface UserDAO {
	int addUser(User user);
	User getUser(int user_id);
	void updateUser(User user);
	void deleteUser(int user_id);
	List <User>getAllUsers();
	User getUserByEmailAndPassword(String email, String password);
}
