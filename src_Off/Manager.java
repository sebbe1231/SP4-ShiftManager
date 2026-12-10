import java.time.LocalTime;

public class Manager extends User {

    public Manager(String username, String password, String name){
        super(username, password, name, managerLevel);
    }

    public void assignShift(Shift shift, Employee employee){
        shift.assign(employee);

    }

    public void edit(Shift shift, localTime start, localTime end){
        shift.setTime(start, end);
    }

    public void addWorkstation(Timesheet ts, String name){
        ts.addWorkstation(new Workstation(name));
    }

    public void acceptShiftRequest(ShiftReqeust reqeust){
        reqeust.accept();
    }

    public void rejectShiftRequest(ShiftRequest request){
        request.reject();
    }
}
