<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout Page</title>
<link rel="stylesheet" href="css/style.css">

<style>
body{
    font-family: Arial;
    background-color: #f4f4f4;
}
.container{
    width: 50%;
    margin: 50px auto;
    background: white;
    padding: 20px;
    border-radius: 8px;
    box-shadow: 0px 0px 10px gray;
}
h2{
    text-align: center;
}
input, textarea{
    width: 100%;
    padding: 8px;
    margin: 8px 0;
}
button{
    background-color: green;
    color: white;
    padding: 10px;
    border: none;
    width: 100%;
    cursor: pointer;
}
button:hover{
    background-color: darkgreen;
}
</style>

</head>
<body>

<div class="container">
    <h2>Checkout</h2>

    <form action="CheckoutServlet" method="post">
        
        <label>Full Name</label>
        <input type="text" name="fullname" required>

        <label>Email</label>
        <input type="email" name="email" required>

        <label>Mobile Number</label>
        <input type="text" name="mobile" required>

        <label>Delivery Address</label>
        <textarea name="address" rows="4" required></textarea>

        <label>Payment Method</label>
        <select name="payment">
            <option value="COD">Cash on Delivery</option>
            <option value="UPI">UPI</option>
            <option value="Card">Credit/Debit Card</option>
        </select>

        <br><br>

        <button type="submit">Place Order</button>

    </form>
</div>

</body>
</html>