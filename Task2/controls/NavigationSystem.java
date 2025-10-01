package Task2.controls;

import Task2.interfaces_imp.RocketSubsystem;

public class NavigationSystem extends RocketSubsystem {
    private double altitude = 0.0;
    private double velocity = 0.0;

    public NavigationSystem() {
        super("Navigation System");
    }

    @Override
    public boolean performSystemCheck() {
        return operational; // Always operational for simulation
    }

    public void updatePosition(double altitudeGain, double velocityGain) {
        altitude += altitudeGain;
        velocity += velocityGain;
    }

    public double getAltitude() {
        return altitude;
    }

    public double getVelocity() {
        return velocity;
    }
}
