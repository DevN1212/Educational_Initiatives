package Task2.states;

import Task2.states.MissionCompleteState;
import Task2.controls.MissionControl;
import Task2.states.MissionState;

public class FlightState implements MissionState {
    @Override
    public void handleInput(String input, MissionControl control) {
        String[] parts = input.toLowerCase().split("\\s+");
        String command = parts[0];

        switch (command) {
            case "pause":
                control.pauseUpdates();
                break;
            case "resume":
                control.resumeUpdates();
                break;
            case "fast_forward":
                if (parts.length > 1) {
                    try {
                        int seconds = Integer.parseInt(parts[1]);
                        control.fastForward(seconds);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid format. Usage: fast_forward X");
                    }
                } else {
                    System.out.println("Usage: fast_forward X (where X is seconds)");
                }
                break;
            default:
                System.out.println("Available commands: pause, resume, fast_forward X, status");
        }
    }

    @Override
    public String getStateName() {
        return "In Flight";
    }

    @Override
    public boolean canTransitionTo(MissionState newState) {
        return newState instanceof MissionCompleteState;
    }
}
