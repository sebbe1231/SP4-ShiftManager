package dk.shiftmanager.database;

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
}
