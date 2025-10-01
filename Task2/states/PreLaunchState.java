package Task2.states;

import Task2.states.ChecksCompleteState;
import Task2.controls.MissionControl;
import Task2.states.MissionState;

public class PreLaunchState implements MissionState {
    @Override
    public void handleInput(String input, MissionControl control) {
        switch (input.toLowerCase()) {
            case "start_checks":
                control.executeSystemChecks();
                break;
            case "launch":
                System.out.println("Cannot launch! Pre-launch checks must be completed first.");
                break;
            default:
                System.out.println("Available commands: start_checks");
        }
    }

    @Override
    public String getStateName() {
        return "Pre-Launch";
    }

    @Override
    public boolean canTransitionTo(MissionState newState) {
        return newState instanceof ChecksCompleteState;
    }
}
