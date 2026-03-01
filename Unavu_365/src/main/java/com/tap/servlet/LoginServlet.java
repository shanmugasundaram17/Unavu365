
package com.tap.servlet;

import java.io.IOException;

import com.unavu.daoimpl.UserDAOImpl;
import com.unavu.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        UserDAOImpl userDAO = new UserDAOImpl();
        User user = userDAO.getUserByEmailAndPassword(email, password);

        if (user != null) {

            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            resp.sendRedirect("restaurant");  // or checkout.jsp if coming from checkout

        } else {
            req.setAttribute("errorMsg", "Invalid Email or Password");
            req.getRequestDispatcher("Login.jsp").forward(req, resp);
        }
    }
}
