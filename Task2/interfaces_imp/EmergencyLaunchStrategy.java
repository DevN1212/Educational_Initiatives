package Task2.interfaces_imp;

import Task2.controls.RocketVehicle;
import Task2.states.RocketStage;

class EmergencyLaunchStrategy implements LaunchStrategy {
    @Override
    public void executeLaunch(RocketVehicle rocket) {
        System.out.println("⚡ Executing Emergency Launch Protocol");
        System.out.println("EMERGENCY LAUNCH - IMMEDIATE IGNITION!");
        rocket.initiateStage(RocketStage.STAGE_1);
    }

    @Override
    public String getStrategyName() {
        return "Emergency Launch";
    }
}
