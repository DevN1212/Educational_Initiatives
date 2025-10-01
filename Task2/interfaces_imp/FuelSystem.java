package Task2.interfaces_imp;

import Task2.interfaces_imp.RocketSubsystem;

public class FuelSystem extends RocketSubsystem {
    private double fuelLevel = 100.0;

    public FuelSystem() {
        super("Fuel System");
    }

    @Override
    public boolean performSystemCheck() {
        operational = fuelLevel > 0;
        return operational;
    }

    public void consumeFuel(double amount) {
        fuelLevel = Math.max(0, fuelLevel - amount);
    }

    public double getFuelLevel() {
        return fuelLevel;
    }
}
