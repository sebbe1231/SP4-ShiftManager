package dk.shiftmanager.database;

import java.sql.*;

public class TeamRepository {
    public static void addTeam(String name, int companyId) throws SQLException {
        String sql = """
                INSERT INTO teams (name, company_id)
                VALUES (?, ?)
                """;

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setInt(2, companyId);

            statement.executeUpdate();
        }
    }

    public static void addUserToTeam(int userId, int teamId, boolean isManager) throws SQLException {
        String sql = """
                INSERT INTO team_users (user_id, team_id, is_manager)
                VALUES (?, ?, ?)
                """;

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            statement.setInt(2, teamId);
            statement.setBoolean(3, isManager);

            statement.executeUpdate();
        }
    }

    public static void removeUserFromTeam(int userId, int teamId) throws SQLException {
        String sql = """
                DELETE FROM team_users WHERE user_id = ? AND team_id = ?
                """;

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            statement.setInt(2, teamId);

            statement.executeUpdate();
        }
    }
}
