
package com.app.controller;

import java.io.IOException;

import com.app.model.User;
import com.app.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;


public class RegisterController extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = new User();
        user.setName(req.getParameter("name"));
        user.setEmail(req.getParameter("email"));
        user.setPassword(req.getParameter("password"));

        UserService service = new UserService();

        if (service.registerUser(user)) {
            resp.sendRedirect("login.jsp");
        } else {
            resp.getWriter().println("Registration Failed");
        }
    }
}

