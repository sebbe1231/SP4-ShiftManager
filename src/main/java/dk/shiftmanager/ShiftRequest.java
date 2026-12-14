package dk.shiftmanager;

public class ShiftRequest {
    private Employee employee;
    private Shift shift;
    private RequestType type;
    private RequestStatus status;

    public ShiftRequest(Employee employee, Shift shift, RequestType type){
        this.employee = employee;
        this.shift = shift;
        this.type = type;
        this.status = RequestStatus.PENDING;
    }

    public boolean accept() {
        if (!isPending()) return false;
        if (type == RequestType.TAKE_SHIFT) {
            if (!shift.isRequestable()) return false;
            shift.assign(employee);
        } else {
            shift.markSick();
        }
        status = RequestStatus.ACCEPTED;
        return true;
    }

    public boolean reject() {
        if (!isPending()) return false;
        status = RequestStatus.REJECTED;
        return true;
    }

    public boolean cancel(){
        if (status == RequestStatus.PENDING){
            status = RequestStatus.CANCELLED;
            return true;
        }
        else{
            return false;
        }
    }

    public boolean isPending(){
        return status == RequestStatus.PENDING;
    }

    public Employee getEmployee() {
        return employee;
    }



}
