package dk.shiftmanager.database;

import dk.shiftmanager.Employee;
import dk.shiftmanager.Manager;
import dk.shiftmanager.User;

import java.sql.*;

public class UserRepository {
    public static void addUser(String name, String passwordHash, String email) throws SQLException{
        String sql = """
                INSERT INTO users (name, password_hash, email)
                VALUES (?, ?, ?)
                """;

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setString(2, passwordHash);
            statement.setString(3, email);

            statement.executeUpdate();
        }
    }

    public static User getUser(int userId)  throws SQLException{
        String sql = """
                SELECT users.id, users.name, teams.name AS team_name, team_users.is_manager
                FROM users
                LEFT JOIN team_users ON users.id = team_users.user_id
                LEFT JOIN teams ON team_users.team_id = teams.id
                WHERE users.id = ?
                """;

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {
                if(result.next()) {
                    if(result.getBoolean("is_manager")) {
                        return new Manager(result.getInt("id"), result.getString("name"), "1234", result.getString("name"));
                    }
                    return new Employee(result.getInt("id"), result.getString("name"), "1234", result.getString("name"));
                }
                return null;
            }
        }
    }

    public static User login(String email, String password) throws SQLException {
        String sql = """
                SELECT id
                FROM users
                WHERE email = ? AND password_hash = ?
                """;

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            statement.setString(2, password);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return getUser(result.getInt("id"));
                }
                return null;
            }
        }
    }

    public static int getUserId(String email) throws SQLException {
        String sql = """
                SELECT id FROM users WHERE email = ?
                """;

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);

            ResultSet result = statement.executeQuery();
            if (result.next()) {
                return result.getInt("id");
            }
            return -1;
        }
    }
}
