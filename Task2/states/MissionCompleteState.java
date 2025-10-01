package Task2.states;

import Task2.models.MissionResult;
import Task2.controls.MissionControl;
import Task2.states.MissionState;

public class MissionCompleteState implements MissionState {
    private final MissionResult result;

    public MissionCompleteState(MissionResult result) {
        this.result = result;
    }

    @Override
    public void handleInput(String input, MissionControl control) {
        System.out.println("Mission complete. Result: " + result.getDescription());
    }

    @Override
    public String getStateName() {
        return "Mission Complete";
    }

    @Override
    public boolean canTransitionTo(MissionState newState) {
        return false; // Terminal state
    }
}
