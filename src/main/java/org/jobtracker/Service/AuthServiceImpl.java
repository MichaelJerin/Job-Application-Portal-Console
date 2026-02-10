package org.jobtracker.Service;

import org.jobtracker.model.User;
import org.jobtracker.storage.UserDAO;
import org.jobtracker.storage.UserDAOImpl;

import java.sql.Connection;

public class AuthServiceImpl implements AuthService {

    private UserDAO userDAO;

    public AuthServiceImpl() {
        userDAO = new UserDAOImpl();
    }

    @Override
    public boolean register(String userName, String password) {

        if(userName == null || userName.isEmpty()) {
            System.out.println("Username cannot be empty");
            return false;
        }

        if(password == null || password.length() < 8) {
            System.out.println("Password must be at least 8 letters");
            return false;
        }

        User user = new User(0, userName, password);
        return userDAO.registerUser(user);
    }

    @Override
    public User login(String userName, String password) {
        return userDAO.login(userName, password);
    }
}
