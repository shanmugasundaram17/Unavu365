package com.unavu.model;

public class OrderItem {
	  private int order_item_id;
	    private int order_id;
	    private String item_name;
	    private int qty;
	    private double total_price;
	    
	    public OrderItem() {
			// TODO Auto-generated constructor stub
		}

		public OrderItem(int order_item_id, int order_id, String item_name, int qty, double total_price) {
			super();
			this.order_item_id = order_item_id;
			this.order_id = order_id;
			this.item_name = item_name;
			this.qty = qty;
			this.total_price = total_price;
		}

		public int getOrder_item_id() {
			return order_item_id;
		}

		public void setOrder_item_id(int order_item_id) {
			this.order_item_id = order_item_id;
		}

		public int getOrder_id() {
			return order_id;
		}

		public void setOrder_id(int order_id) {
			this.order_id = order_id;
		}

		public String getItem_name() {
			return item_name;
		}

		public void setItem_name(String item_name) {
			this.item_name = item_name;
		}

		public int getQty() {
			return qty;
		}

		public void setQty(int qty) {
			this.qty = qty;
		}

		public double getTotal_price() {
			return total_price;
		}

		public void setTotal_price(double total_price) {
			this.total_price = total_price;
		}

		@Override
		public String toString() {
			return "OrderItem [order_item_id=" + order_item_id + ", order_id=" + order_id + ", item_name=" + item_name
					+ ", qty=" + qty + ", total_price=" + total_price + "]";
		}
		
	    

}
