package com.unavu.model;

import java.sql.Timestamp;

public class Order {
	
	private int order_id;
    private int user_id;
    private int restaurant_id;
    private double totalAmount;
    private Timestamp orderDate;
    private String address;
    private String paymentMethod;
    private String status;
    
    public Order() {
		// TODO Auto-generated constructor stub
	}

	public Order(int order_id, int user_id, int restaurant_id, double totalAmount, Timestamp orderDate, String address,
			String paymentMethod, String status) {
		super();
		this.order_id = order_id;
		this.user_id = user_id;
		this.restaurant_id = restaurant_id;
		this.totalAmount = totalAmount;
		this.orderDate = orderDate;
		this.address = address;
		this.paymentMethod = paymentMethod;
		this.status = status;
	}

	public int getOrderId() {
		return order_id;
	}

	public void setOrderId(int order_id) {
		this.order_id = order_id;
	}

	public int getUserId() {
		return user_id;
	}

	public void setUserId(int user_id) {
		this.user_id = user_id;
	}

	public int getRestaurantId() {
		return restaurant_id;
	}

	public void setRestaurantId(int restaurant_id) {
		this.restaurant_id = restaurant_id;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Timestamp getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Timestamp orderDate) {
		this.orderDate = orderDate;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Order [orderId=" + order_id + ", userId=" + user_id + ", restaurantId=" + restaurant_id + ", totalAmount="
				+ totalAmount + ", orderDate=" + orderDate + ", address=" + address + ", paymentMethod=" + paymentMethod
				+ ", status=" + status + "]";
	}
	
    

}
