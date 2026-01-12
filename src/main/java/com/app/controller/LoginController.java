package com.app.controller;

import java.io.IOException;

import com.app.model.User;
import com.app.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

public class LoginController extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        UserService service = new UserService();
        User user = service.loginUser(email, password);

        if (user != null) {
            req.getSession().setAttribute("user", user);
            resp.sendRedirect("success.jsp");
        } else {
            resp.getWriter().println("Invalid Credentials");
        }
    }
}
