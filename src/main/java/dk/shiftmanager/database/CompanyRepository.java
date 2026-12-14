package dk.shiftmanager.database;

import dk.shiftmanager.Company;

import java.sql.*;

public class CompanyRepository {
    public static void addCompany(String name, String passwordHash, String email) throws SQLException {
        String sql = """
                INSERT INTO companies (name, password_hash, email)
                VALUES (?, ?, ?)
                """;

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setString(2, passwordHash);
            statement.setString(3, email);

            statement.executeUpdate();
        }
    }

    public static Company login(String email, String password) throws SQLException {
        String sql = """
                SELECT id, name, password_hash, email
                FROM companies
                WHERE email = ? AND password_hash = ?
                """;

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            statement.setString(2, password);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return new Company(
                            result.getInt("id"),
                            result.getString("name"),
                            result.getString("password_hash"),
                            result.getString("email"));
                }
                return null;
            }
        }
    }
}
