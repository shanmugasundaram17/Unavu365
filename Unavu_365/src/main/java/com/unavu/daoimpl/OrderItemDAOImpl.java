package com.unavu.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.tap.util.DBconnection;
import com.unavu.dao.OrderItemDAO;
import com.unavu.model.OrderItem;

public class OrderItemDAOImpl implements OrderItemDAO{
	 private static final String INSERT_SQL =
		        "INSERT INTO order_items (order_id, item_name, qty, total_price) VALUES (?, ?, ?, ?)";

	@Override
	public int addOrderItem(OrderItem item) {
		int result = 0;

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, item.getOrder_id());
            ps.setString(2, item.getItem_name());
            ps.setInt(3, item.getQty());
            ps.setDouble(4, item.getTotal_price());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
	}

}
