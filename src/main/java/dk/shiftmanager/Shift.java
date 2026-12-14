package dk.shiftmanager;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalTime;

public class Shift {

    private DayOfWeek day;
    private LocalTime startTime;
    private LocalTime endTime;
    private double hourlyRate;
    private ShiftType type;
    private ShiftStatus status;
    private Workstation workstation;
    private Employee employee;

    public Shift(Workstation workstation, DayOfWeek day, LocalTime startTime, LocalTime endTime, double hourlyRate, ShiftType type){
        this.workstation = workstation;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
        this.hourlyRate = hourlyRate;
        this.type = type;
        this.status = ShiftStatus.OPEN;
    }


    public double getHours(){
        Duration duration = Duration.between(startTime, endTime);
        if(duration.isNegative()){
            duration = duration.plusHours(24);
        }
        return (double) duration.toMinutes() / 60;
    }

    public double getPay(){
        double pay = getHours() * hourlyRate * type.getPayMultiplier();
        if(day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY){
            pay *= 1.5;
        }
        return pay;
    }

    public boolean isRequestable(){
        return status == ShiftStatus.OPEN || status == ShiftStatus.SICK;
    }

    public void assign(Employee employee){
        this.employee = employee;
        this.status = ShiftStatus.ASSIGNED;
    }

    public void markSick(){
        this.status = ShiftStatus.SICK;
    }

    public void setTime(LocalTime start, LocalTime end){
        this.startTime = start;
        this.endTime = end;
    }

    public Workstation getWorkstation() {
        return workstation;
    }

    public DayOfWeek getDay() {
        return day;
    }

    public Employee getEmployee() {
        return employee;
    }

}
