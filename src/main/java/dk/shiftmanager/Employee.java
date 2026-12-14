package dk.shiftmanager;

import java.util.ArrayList;

public class Employee extends User {

    public Employee(int id, String username, String password, String name){
        super(id, username, password, name, employeeLevel);
    }

    public ArrayList<Shift> getMyShifts(Timesheet ts){
        return ts.getShiftsFor(this);
    }

    public ShiftRequest requestShift(Timesheet ts, Shift shift){
        if(!shift.isRequestable()){
            return null;
        }
        ShiftRequest request = new ShiftRequest(this, shift, RequestType.TAKE_SHIFT);
        ts.addRequest(request);
        return request;
    }

    public ShiftRequest requestSickDay(Timesheet ts, Shift shift){
        if (!ts.getShiftsFor(this).contains(shift)){return null;
        }
        ShiftRequest request = new ShiftRequest(this, shift, RequestType.SICK_DAY);
        ts.addRequest(request);
        return request;
    }

    public boolean cancelRequest(ShiftRequest request){
        return request.cancel();
    }


}
