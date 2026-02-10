package org.jobtracker.storage;

import org.jobtracker.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAOImpl implements UserDAO{
    private Connection connection;

    public UserDAOImpl() {
        connection = DBConnection.getInstance().getConnection();
    }

    public boolean registerUser(User user) {

        String sql = "INSERT INTO users(username, password) VALUES (?, ?)";

        try(PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, user.getUserName());
            preparedStatement.setString(2, user.getPassword());

            int row = preparedStatement.executeUpdate();
            return row > 0;

        } catch (SQLException e) {
            return false;
        }
    }

    public User login(String userName, String password) {

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try(PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, userName);
            preparedStatement.setString(2, password);

            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()) {
                return new User(
                        resultSet.getInt("id"),
                        resultSet.getString("username"),
                        resultSet.getString("password")
                );
            }
        } catch (SQLException e) {
            return null;
        }

        return null;
    }
}
