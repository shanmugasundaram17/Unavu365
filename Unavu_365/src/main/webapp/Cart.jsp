<%@ page import="java.util.*, com.unavu.model.Cart, com.unavu.model.CartItem" %>
<!DOCTYPE html>
<html>
<head>
    <title>Your Cart</title>
    <link rel="stylesheet" href="Cart.css">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1 class="page-title">Your Cart</h1>

<div class="cart-container">

<%
    Cart cart = (Cart) session.getAttribute("cart");
    Integer restaurant_id = (Integer) session.getAttribute("oldRestaurant_id");

    if (cart != null && cart.getItems() != null && !cart.getItems().isEmpty()) {
        for (CartItem item : cart.getItems()) {
%>
 
    <div class="cart-item">
        <div class="cart-item-details">
            <h3><%= item.getName() %></h3>
            <p>Price: <%= item.getPrice() %></p>
            <p>Item Total: <%= cart .getTotalPrice() %></p>
        </div>

        <div class="quantity-controls">

            <!-- PLUS -->
            <form action="cart" >
                <input type="hidden" name="item_id" value="<%= item.getItem_id() %>">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="restaurant_id" value="<%= restaurant_id %>">
                <input type="hidden" name="quantity" value="<%= item.getQuantity() + 1 %>">
                <button class="qty-btn">+</button>
            </form>

            <span class="qty"><%= item.getQuantity() %></span>

            <!-- MINUS -->
            <form action="cart">
                <input type="hidden" name="item_id" value="<%= item.getItem_id() %>">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="restaurant_id" value="<%= restaurant_id %>">
                <input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
                <button class="qty-btn"
                    <%= item.getQuantity() == 1 ? "disabled" : "" %>>-</button>
            </form>

            <!-- REMOVE -->
            <form action="cart">
                <input type="hidden" name="item_id" value="<%= item.getItem_id() %>">
                <input type="hidden" name="action" value="remove">
                <input type="hidden" name="restaurant_id" value="<%= restaurant_id %>">
                <button class="remove-btn">Remove</button>
            </form>

        </div>
    </div>

<%
        }
%>

    <!-- GRAND TOTAL -->
    <div class="total-box">
        Grand Total: <%= cart.getTotalPrice() %>
    </div>

    <!-- ACTION BUTTONS -->
    <div class="cart-actions">
        <a href="menu?restaurant_id=<%= restaurant_id %>" class="btn secondary">
            Add More Items
        </a>

        <form action="checkout.jsp" method="post">
            <button class="btn primary">Proceed to Checkout</button>
        </form>
    </div>

<%
    } else {
%>

    <!-- EMPTY CART -->
    <div class="empty-cart">
        <p>Your cart is empty</p>
        <a href="menu?restaurant_id=<%= restaurant_id %>" class="btn primary">
            Add Items
        </a>
    </div>

<%
    }
%>

</div>
</body>
</html>
