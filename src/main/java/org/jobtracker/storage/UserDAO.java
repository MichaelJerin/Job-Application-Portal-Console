package org.jobtracker.storage;

import org.jobtracker.model.User;

public interface UserDAO {

    boolean registerUser(User user);

    User login(String username, String password);
}
