package org.jobtracker.Service;

import org.jobtracker.model.User;

public interface AuthService {

    boolean register(String userName, String password);

    User login(String userName, String password);
}
