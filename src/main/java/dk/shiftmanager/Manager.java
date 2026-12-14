package dk.shiftmanager;
import java.time.LocalTime;

public class Manager extends User {

    public Manager(int id, String username, String password, String name){
        super(id, username, password, name, managerLevel);
    }

    public void assignShift(Shift shift, Employee employee){
        shift.assign(employee);

    }

    public void edit(Shift shift, LocalTime start, LocalTime end){
        shift.setTime(start, end);
    }

    public void addWorkstation(Timesheet ts, String name){
        ts.addWorkstation(new Workstation(name));
    }

    public void acceptShiftRequest(ShiftRequest request){
        request.accept();
    }

    public void rejectShiftRequest(ShiftRequest request){
        request.reject();
    }
}
