package Task2.controls;

import Task2.interfaces_imp.RocketSubsystem;
import Task2.states.RocketStage;

public class PropulsionSystem extends RocketSubsystem {
    private RocketStage currentStage = RocketStage.PRE_LAUNCH;

    public PropulsionSystem() {
        super("Propulsion System");
    }

    @Override
    public boolean performSystemCheck() {
        return operational;
    }

    public void transitionToStage(RocketStage newStage) {
        currentStage = newStage;
    }

    public RocketStage getCurrentStage() {
        return currentStage;
    }
}
