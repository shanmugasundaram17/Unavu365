package com.tap.servlet;

import java.io.IOException;

import com.unavu.daoimpl.MenuDAOImpl;
import com.unavu.model.Cart;
import com.unavu.model.CartItem;
import com.unavu.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/cart")
public class CartServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		Cart cart = (Cart)session.getAttribute("cart");
		Integer oldRestaurant_id = (Integer)session.getAttribute("oldRestaurant_id");
		
		int  restaurant_id= Integer.parseInt(req.getParameter("restaurant_id"));
		
		if(cart==null || oldRestaurant_id != restaurant_id) {
			
			cart = new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("oldRestaurant_id", restaurant_id);
			
		}
		
		String action = req.getParameter("action");
		
		if(action.equals("add")) {
			addItemToCart(req,cart);
		}
		else if (action.equals("update")) {
			updateItemToCart(req,cart);
		}
		else if (action.equals("remove")) {
			deleteItemToCart(req,cart);
		}
		
		resp.sendRedirect("Cart.jsp");

		
	}
	private void addItemToCart(HttpServletRequest req, Cart cart) {
		int item_id = Integer.parseInt(req.getParameter("item_id"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		
		MenuDAOImpl menuDAOImpl = new MenuDAOImpl();
		Menu menu = menuDAOImpl.getMenuById(item_id);
		String name = menu.getName();
		double price = menu.getPrice();
		
		CartItem cartItem = new CartItem(item_id,name,price, quantity);
		cart.addItem(cartItem);
		
		
	}

	private void deleteItemToCart(HttpServletRequest req, Cart cart) {
		// TODO Auto-generated method stub
		int item_id = Integer.parseInt(req.getParameter("item_id"));
		cart.removeItem(item_id);
		
	}

	private void updateItemToCart(HttpServletRequest req, Cart cart) {
		// TODO Auto-generated method stub
		int item_id = Integer.parseInt(req.getParameter("item_id"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		cart.updateItem(item_id, quantity);
		
		
	}


}
