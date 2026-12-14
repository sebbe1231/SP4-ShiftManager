package dk.shiftmanager;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;

public class Timesheet {

    private int weekNumber;
    private int year;
    private ArrayList<Workstation> workstations;
    private ArrayList<Shift> shifts;
    private ArrayList<ShiftRequest> requests;

    public Timesheet(int weekNumber, int year){
        this.weekNumber = weekNumber;
        this.year = year;
        this.workstations = new ArrayList<>();
        this.shifts = new ArrayList<>();
        this.requests = new ArrayList<>();

    }

    public int getWeekNumber() {
        return weekNumber;
    }

    public int getYear() {
        return year;
    }

    public ArrayList<Workstation> getWorkstations() {
        return workstations;
    }

    public void addWorkstation(Workstation workstation){
        workstations.add(workstation);
        for (DayOfWeek day : DayOfWeek.values()){
            shifts.add(new Shift(workstation, day, LocalTime.of(8, 0), LocalTime.of(16, 0), 150.0, ShiftType.MORNING));
        }
    }

    public Shift getShift(Workstation workstation, DayOfWeek day){
        for (Shift shift : shifts){
            if (shift.getWorkstation() == workstation && shift.getDay() == day){
                return shift;
            }
        } return null;
    }

    public ArrayList<Shift> getShiftsFor(Employee employee) {
        ArrayList<Shift> result = new ArrayList<>();
        for (Shift shift : shifts) {
            if (shift.getEmployee() == employee ){
                result.add(shift);
            }
        } return result;
    }

    public void addRequest(ShiftRequest request){
        requests.add(request);
    }

    public ArrayList<ShiftRequest> getPendingRequests() {
        ArrayList<ShiftRequest> result = new ArrayList<>();
        for (ShiftRequest request : requests) {
            if (request.isPending()) {
                result.add(request);
            }
        }
        return result;
    }

    public ArrayList<ShiftRequest> getRequestsBy(Employee employee){
        ArrayList<ShiftRequest> result = new ArrayList<>();
        for (ShiftRequest request : requests){
            if (request.getEmployee() == employee){
                result.add(request);
            }
        }
        return result;
    }

}
