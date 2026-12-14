package dk.shiftmanager.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ShiftRequestRepository {
    public static void addShiftRequest(int userId, int shiftId) throws SQLException {
        String sql = """
                INSERT INTO shift_requests (user_id, shift_id)
                VALUES (?, ?)
                """;

        try (Connection connection = DBConnector.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            statement.setInt(2, shiftId);

            statement.executeUpdate();
        }
    }
}
