package dk.shiftmanager;

public class Workstation {
    private String name;

    public Workstation(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    @Override
    public String toString(){
        return name;
    }


}
