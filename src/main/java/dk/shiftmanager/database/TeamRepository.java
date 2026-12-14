package dk.shiftmanager.database;

import java.sql.*;
import java.util.ArrayList;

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

    public static int getTeamId(String name, int companyId) throws SQLException {
        String sql = """
                SELECT id FROM teams WHERE name = ? AND company_id = ?
                """;

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setInt(2, companyId);

            ResultSet result = statement.executeQuery();
            if (result.next()) {
                return result.getInt("id");
            }
            return -1;
        }
    }

    public static ArrayList<String> getTeamNames(int companyId) throws SQLException {
        String sql = """
                SELECT name FROM teams WHERE company_id = ?
                """;
        ArrayList<String> teams = new ArrayList<>();

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, companyId);

            ResultSet result = statement.executeQuery();
            while (result.next()) {
                teams.add(result.getString("name"));
            }
        }
        return teams;
    }

    public static ArrayList<String> getTeamUsers(int companyId) throws SQLException {
        String sql = """
                SELECT users.name, users.email, teams.name AS team_name, team_users.is_manager
                FROM team_users
                JOIN users ON users.id = team_users.user_id
                JOIN teams ON teams.id = team_users.team_id
                WHERE teams.company_id = ?
                """;
        ArrayList<String> users = new ArrayList<>();

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, companyId);

            ResultSet result = statement.executeQuery();
            while (result.next()) {
                String role = "Employee";
                if (result.getBoolean("is_manager")) {
                    role = "Manager";
                }
                users.add(result.getString("name") + " - " + result.getString("email") + " - " + result.getString("team_name") + " - " + role);
            }
        }
        return users;
    }
}
