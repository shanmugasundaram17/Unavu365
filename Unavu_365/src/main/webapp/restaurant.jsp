<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List" %>
	<%@ page import="com.unavu.model.Restaurant" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Unavu365 - Restaurants</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet" href="style.css">
</head>

<body>

<header class="topbar">
    <div class="logo">Unavu365</div>
    <nav>
        <a class="active">Home</a>
        <a>Login</a>
        <a href="Cart.jsp">Cart</a>
        <a>Profile</a>
    </nav>
</header>









<section class="restaurant-grid">

	<%
	List<Restaurant> allRestaurants =(List<Restaurant>)request.getAttribute("allRestaurants");
	
	
	for (Restaurant restaurant : allRestaurants) {
	%>
	
	<a href="menu?restaurant_id=<%= restaurant.getRestaurant_id()   %>">
	
		<div class="card">
        <img src=  <%=restaurant.getImage_url()%> />
        <div class="card-body">
            <h3><%=restaurant.getName() %></h3>

            <div class="meta">
                <span class="rating">⭐ <%=restaurant.getRating() %></span>
                <span class="eta"><%=restaurant.getEta() %></span>
            </div>

            <p class="cuisine"><%=restaurant.getCuisineType()%></p>

        </div>
    </div>
    </a>
    <%	

    
	}
	
	%>

    <!-- RESTAURANT CARD -->
    

    <!-- DUPLICATE CARDS TO REACH 20 -->
    
</section>


</body>
</html>
