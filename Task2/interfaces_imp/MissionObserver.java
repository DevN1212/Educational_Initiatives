package Task2.interfaces_imp;

import Task2.models.MissionResult;
import Task2.states.MissionState;
import Task2.states.RocketStage;

/**
 * Observer Pattern - Interface for mission event observers
 */
public interface MissionObserver {
    void onMissionStateChange(MissionState state);

    void onStageTransition(RocketStage from, RocketStage to);

    void onMissionComplete(MissionResult result);
}
