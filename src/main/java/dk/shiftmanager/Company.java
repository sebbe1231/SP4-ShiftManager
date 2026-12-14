package dk.shiftmanager;

import dk.shiftmanager.database.*;

import java.sql.SQLException;
import java.util.ArrayList;

public class Company {
    private int id;
    private String name;
    private String password;
    private String email;
    private ArrayList<User> employees;
//    ArrayList<Timesheet> timesheets;

    public Company(int id, String name, String password, String email) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.email = email;
        this.employees = new ArrayList<>();
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public void createUser(String name, String passwordHash, String email) {
        try {
            UserRepository.addUser(name, passwordHash, email);
        } catch (SQLException e) {
            System.out.println("SQL error could not add user to database \n" + e);
        }
    }

    public void addUserToTeam(int userId, int teamId, boolean isManager) {
        try {
            TeamRepository.addUserToTeam(userId, teamId, isManager);
        } catch (SQLException e) {
            System.out.println("SQL error could not add user to team \n" + e);
        }
    }

    public void removeUserFromTeam(int userId, int teamId) {
        try {
            TeamRepository.removeUserFromTeam(userId, teamId);
        } catch (SQLException e) {
            System.out.println("SQL error could not remove user from team \n" + e);
        }
    }

    public User findUser(int userId) {
        try {
            return UserRepository.getUser(userId);
        } catch (SQLException e) {
            System.out.println("SQL error could not get user by id \n" + e);
            return null;
        }
    }

    public ArrayList<User> getEmployees() {
        return employees;
    }


}
