package dk.shiftmanager.database;

import java.sql.*;

public class ShiftRepository {
    public static void addShift(int userId, int teamId, boolean isAvailable, String date, String startTime, String endTime) throws SQLException {
        String sql = """
                INSERT INTO shifts (user_id, team_id, is_available, date, start_time, end_time)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            statement.setInt(2, teamId);
            statement.setBoolean(3, isAvailable);
            statement.setString(4, date);
            statement.setString(5, startTime);
            statement.setString(6, endTime);

            statement.executeUpdate();
        }
    }
}
