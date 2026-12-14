package dk.shiftmanager;

import dk.shiftmanager.database.DBInitializer;

import java.sql.SQLException;

public class ShiftManager {
    void main() {
        try {
            DBInitializer.initialize();
            System.out.println("Database connected successfully!");
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
        }
    }
}
