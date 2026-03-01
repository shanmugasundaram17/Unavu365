<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Login</title>

<style>
body{
    font-family: Arial;
    background-color: #f2f2f2;
}
.container{
    width: 35%;
    margin: 80px auto;
    background: white;
    padding: 25px;
    border-radius: 8px;
    border-radius: 8px;
    box-shadow: 0px 0px 10px gray;
}
h2{
    text-align: center;
}
input{
    width: 100%;
    padding: 8px;
    margin: 10px 0;
}
button{
    width: 100%;
    padding: 10px;
    background-color: blue;
    color: white;
    border: none;
    cursor: pointer;
}
button:hover{
    background-color: darkblue;
}
.error{
    color: red;
    text-align: center;
}
</style>

</head>
<body>

<div class="container">
    <h2>User Login</h2>

    <!-- Error Message -->
    <%
        String error = (String) request.getAttribute("errorMsg");
        if(error != null){
    %>
        <p class="error"><%= error %></p>
    <%
        }
    %>

    <form action="LoginServlet" method="post">
        
        <label>Email</label>
        <input type="email" name="email" required>

        <label>Password</label>
        <input type="password" name="password" required>

        <button type="submit">Login</button>

    </form>

</div>

</body>
</html>