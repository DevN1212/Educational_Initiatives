package Task2.states;

import Task2.controls.MissionControl;

/**
 * State Pattern - Interface for mission states
 */
public interface MissionState {
    void handleInput(String input, MissionControl missionControl);

    String getStateName();

    boolean canTransitionTo(MissionState newState);
}
