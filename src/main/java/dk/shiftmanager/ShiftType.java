package dk.shiftmanager;

public enum ShiftType {
    MORNING(1.00),
    EVENING(1.25),
    NIGHT(1.50);

    private final double payMultiplier;

    ShiftType(double multiplier) {
        this.payMultiplier = multiplier;
    }

    public double getPayMultiplier(){
        return payMultiplier;
    }
}
