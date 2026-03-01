package com.unavu.daoimpl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.tap.util.DBconnection;
import com.unavu.dao.OrderDAO;
import com.unavu.model.Order;
public class OrderDAOImpl implements OrderDAO{
	 private static final String INSERT_SQL ="INSERT INTO orders (user_id, restaurant_id, total_amount, order_date,"
	 		+ " address, payment_method, status)"+ " VALUES (?, ?, ?, ?, ?, ?, ?)";
	public int addOrder(Order order) {
		 int order_id = 0;

	        try (Connection con = DBconnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {

	            ps.setInt(1, order.getOrderId());
	            ps.setInt(2, order.getRestaurantId());
	            ps.setDouble(3, order.getTotalAmount());
	            ps.setTimestamp(4, order.getOrderDate());
	            ps.setString(5, order.getAddress());
	            ps.setString(6, order.getPaymentMethod());
	            ps.setString(7, order.getStatus());

	            int rows = ps.executeUpdate();

	            if (rows > 0) {
	                ResultSet rs = ps.getGeneratedKeys();
	                if (rs.next()) {
	                    order_id = rs.getInt(1); // generated order_id
	                }
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return order_id;
	}

}
	
	
