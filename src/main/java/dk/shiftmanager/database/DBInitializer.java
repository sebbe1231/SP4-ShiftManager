package dk.shiftmanager.database;

import java.sql.*;

public class DBInitializer {
    public static void initialize() throws SQLException {
        String CompanyTable = """
                CREATE TABLE IF NOT EXISTS companies (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    password_hash TEXT NOT NULL,
                    email TEXT NOT NULL UNIQUE
                );
                """;

        String UserTable = """
                CREATE TABLE IF NOT EXISTS users (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    password_hash TEXT NOT NULL,
                    email TEXT NOT NULL UNIQUE
                );
                """;

        String TeamTable = """
                CREATE TABLE IF NOT EXISTS teams (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    company_id INTEGER NOT NULL,

                    FOREIGN KEY (company_id) REFERENCES companies(id)
                );
                """;

        String TeamUsersTable = """
                CREATE TABLE IF NOT EXISTS team_users (
                    user_id INTEGER NOT NULL,
                    team_id INTEGER NOT NULL,
                    is_manager BOOLEAN NOT NULL DEFAULT FALSE,

                    PRIMARY KEY (user_id, team_id),

                    FOREIGN KEY (user_id) REFERENCES users(id),
                    FOREIGN KEY (team_id) REFERENCES teams(id)
                );
                """;

        String ShiftTable = """
                CREATE TABLE IF NOT EXISTS shifts (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    user_id INTEGER NOT NULL,
                    team_id INTEGER NOT NULL,
                    is_available BOOLEAN NOT NULL DEFAULT FALSE,

                    date TEXT NOT NULL,
                    start_time TEXT NOT NULL,
                    end_time TEXT NOT NULL,

                    FOREIGN KEY (user_id, team_id) REFERENCES team_users(user_id, team_id)
                );
                """;

        try (Connection connection = DBConnector.connect();
             Statement statement = connection.createStatement()) {
            statement.execute(CompanyTable);
            statement.execute(UserTable);
            statement.execute(TeamTable);
            statement.execute(TeamUsersTable);
            statement.execute(ShiftTable);
        }
    }
}
