package dk.shiftmanager.database;

import java.sql.*;

public class DBConnector {
    private static final String URL = "jdbc:sqlite:shiftmanager.db";

    public static Connection connect() throws SQLException {
        Connection connection = DriverManager.getConnection(URL);

        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        }

        return connection;
    }
}
