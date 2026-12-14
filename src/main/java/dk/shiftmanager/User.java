package dk.shiftmanager;

public abstract class User {

    public static final int employeeLevel = 1;
    public static final int managerLevel = 2;

    private int id;
    private String username;
    private String password;
    private String name;
    private int permissionLevel;



    public User(int id, String username, String password, String name, int permissionLevel){
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
        this.permissionLevel = permissionLevel;

    }

    public String getUsername(){
        return username;
    }

    public String getName(){
        return name;
    }

    public int getPermissionLevel(){
        return permissionLevel;
    }

    public boolean checkPassword(String password){
        return this.password.equals(password);
    }
}
