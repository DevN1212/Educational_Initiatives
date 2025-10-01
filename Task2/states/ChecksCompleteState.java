package Task2.states;

import Task2.controls.MissionControl;
import Task2.states.FlightState;
import Task2.states.MissionState;

public class ChecksCompleteState implements MissionState {
    @Override
    public void handleInput(String input, MissionControl control) {
        switch (input.toLowerCase()) {
            case "launch":
                control.initiateLaunch();
                break;
            case "start_checks":
                System.out.println("Pre-launch checks already completed.");
                break;
            default:
                System.out.println("Available commands: launch");
        }
    }

    @Override
    public String getStateName() {
        return "Ready for Launch";
    }

    @Override
    public boolean canTransitionTo(MissionState newState) {
        return newState instanceof FlightState;
    }
}
