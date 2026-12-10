import java.util.ArrayList;

public class Employee extends User {

    public Employee(String username, String password, String name){
        super(username, password, name, employeeLevel);
    }

    public ArrayList<Shift> getMyShifts(Timesheet ts){
        return ts.getShiftsFor(this);
    }

    public ShiftRequest requestShift(Timesheet ts, Shift shift){
        if(!shift.isRequestable()){
            return null;
        }
        ShiftRequest request = new ShiftRequest(this, shift, RequestType.takeShift);
        ts.addRequest(request);
        return request;
    }

    public ShiftRequest requestSickDay(Timesheet ts, Shift shift){
        if (!ts.getShiftsFor(this).contains(shift)){return null;
        }
        ShiftRequest request = new ShiftRequest(this, shift RequestType.sickDay);
        ts.addRequest(request);
        return request;
    }

    public boolean cancelRequest(ShiftRequest request){
        return request.cancel();
    }


}
