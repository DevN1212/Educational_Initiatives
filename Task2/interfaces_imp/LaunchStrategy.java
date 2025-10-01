package Task2.interfaces_imp;

import Task2.controls.RocketVehicle;

/**
 * Strategy Pattern - Interface for different launch strategies
 */
public interface LaunchStrategy {
    void executeLaunch(RocketVehicle rocket);

    String getStrategyName();
}
