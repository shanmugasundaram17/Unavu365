package com.tap.servlet;

import java.io.IOException;
import java.sql.Timestamp;

import com.unavu.daoimpl.OrderDAOImpl;
import com.unavu.daoimpl.OrderItemDAOImpl;
import com.unavu.model.Cart;
import com.unavu.model.CartItem;
import com.unavu.model.Order;
import com.unavu.model.OrderItem;
import com.unavu.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		Cart cart = (Cart)session.getAttribute("cart");
		User user = (User)session.getAttribute("user");
		int restaurant_Id = (Integer)session.getAttribute("oldRestaurant_id");
		String address = req.getParameter("address");
		String payment = req.getParameter("payment");
		
		if(user == null) {
			RequestDispatcher rd = req.getRequestDispatcher("Login.jsp");
			rd.forward(req, resp);
		}
		
		if(cart !=null && user!=null &&!cart.getItems().isEmpty()) {
			
			Order order = new Order();
			order.setUserId(user.getUser_id());
			order.setRestaurantId(restaurant_Id);
			order.setOrderDate(new Timestamp(System.currentTimeMillis()));
			order.setAddress(address);
			order.setStatus("Panding budy>>>");
			order.setPaymentMethod(payment);
			double totalAmount=0.0;
			
			for (CartItem item : cart.getItems()) {
			    totalAmount += item.getPrice() * item.getQuantity();
			}
			order.setTotalAmount(totalAmount);
			
			OrderDAOImpl orderDAOImpl = new OrderDAOImpl();
			
			int orderId = orderDAOImpl.addOrder(order);
			
			OrderItemDAOImpl orderItemImpl = new OrderItemDAOImpl();

			for (CartItem item : cart.getItems()) {

			    int quantity = item.getQuantity();
			    double totalPrice = item.getPrice() * quantity;
			    String name = item.getName();

			    OrderItem orderItem = new OrderItem();
			    orderItem.setOrder_id(orderId);
			    orderItem.setItem_name(name);
			    orderItem.setQty(quantity);
			    orderItem.setTotal_price(totalPrice);

			    orderItemImpl.addOrderItem(orderItem);
			}
			session.removeAttribute("cart");
			session.removeAttribute("oldRestaurant_id");
			resp.sendRedirect("OrderConformation.jsp");
			
			
		}
		else {
			resp.sendRedirect("Cart.jsp");
		}
		
		
		
		
		
		
	}

}
