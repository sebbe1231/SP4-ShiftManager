package dk.shiftmanager.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class WorkStationRepository {
    public static void addWorkStation(int teamId, String name) throws SQLException {
        String sql = """
                INSERT INTO work_stations (team_id, name)
                VALUES (?, ?)
                """;

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, teamId);
            statement.setString(2, name);

            statement.executeUpdate();
        }
    }
}
