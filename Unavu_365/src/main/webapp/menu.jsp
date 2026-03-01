<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
      <%@ page import="java.util.List" %>
	<%@ page import="com.unavu.model.Menu" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Menu</title>
    <link rel="stylesheet" href="menu.css">
</head>
<body>

    <h1 class="page-title">🍽️ Restaurant Menu</h1>

    <div class="menu-container">
    
    
    <%
    List<Menu> menuByRestaurantId =(List<Menu>)request.getAttribute("menuByRestaurant");
    
	for (Menu menu : menuByRestaurantId) { 
	%>
		
		  <div class="menu-card">
            <img src="<%=menu.getImageUrl() %>" alt="<%=menu.getName() %>">
            <div class="menu-details">
                <div class="menu-header">
                    <h3><%=menu.getName() %></h3>
                    <span class="rating">⭐ <%=menu.getRating() %></span>
                </div>
                <p class="description">
                    <%=menu.getDescription() %>.
                </p>
                <div class="menu-footer">
                    <span class="price"><%=menu.getPrice() %></span>
                    <span class="available yes">Available is <%=menu.isAvailable() %></span>
              
                    <form action="cart">
                    
                    		<input type="hidden" name="item_id" value="<%= menu.getMenu_id()%>">
                    		<input type="hidden" name="restaurant_id" value="<%= menu.getRestaurant_id()%>">
                    		<input type="hidden" name="quantity" value="1">
                    		<input type="hidden" name="action" value="add">
                    		<input type="submit" name="add to cart" value="add to cart">
                    
                    
                    
                    </form>
                    
                    
                    
                    
                    
                    
                   
                </div>
            </div>
        </div>
		
		
		
	<%		
	}
    %>
    
    
    
    
    
    
    
    
    
    

        <!-- MENU CARD 1 -->
      


    </div>

</body>
</html>
