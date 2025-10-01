package Task2.interfaces_imp;

import Task2.controls.RocketVehicle;
import Task2.interfaces_imp.LaunchStrategy;
import Task2.states.RocketStage;

/**
 * Strategy Pattern - Standard launch strategy
 */
public class StandardLaunchStrategy implements LaunchStrategy {
    @Override
    public void executeLaunch(RocketVehicle rocket) {
        System.out.println("Executing Standard Launch Protocol");
        System.out.println("T-3... T-2... T-1... IGNITION!");
        rocket.initiateStage(RocketStage.STAGE_1);
    }

    @Override
    public String getStrategyName() {
        return "Standard Launch";
    }
}
