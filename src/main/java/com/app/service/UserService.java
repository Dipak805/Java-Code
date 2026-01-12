package com.app.service;

import com.app.dao.UserDAO;
import com.app.model.User;

public class UserService {

    UserDAO dao = new UserDAO();

    public boolean registerUser(User user) {
        return dao.register(user);
    }

    public User loginUser(String email, String password) {
        return dao.login(email, password);
    }
}

