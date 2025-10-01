package Task2.controls;

import Task2.models.TelemetryData;
import Task2.controls.NavigationSystem;
import Task2.controls.PropulsionSystem;
import Task2.interfaces_imp.FuelSystem;
import Task2.interfaces_imp.MissionObserver;
import Task2.interfaces_imp.RocketComponentFactory;
import Task2.models.MissionResult;
import Task2.states.RocketStage;

import java.util.ArrayList;
import java.util.List;

/**
 * Rocket Vehicle - Aggregate Root following DDD principles
 */
public class RocketVehicle {
    private final FuelSystem fuelSystem;
    private final NavigationSystem navigationSystem;
    private final PropulsionSystem propulsionSystem;
    private final List<MissionObserver> observers = new ArrayList<>();
    private int missionTime = 0;
    private boolean launched = false;

    public RocketVehicle(RocketComponentFactory factory) {
        this.fuelSystem = factory.createFuelSystem();
        this.navigationSystem = factory.createNavigationSystem();
        this.propulsionSystem = factory.createPropulsionSystem();
    }

    public void addObserver(MissionObserver observer) {
        observers.add(observer);
    }

    public boolean performSystemChecks() {
        return fuelSystem.performSystemCheck() &&
                navigationSystem.performSystemCheck() &&
                propulsionSystem.performSystemCheck();
    }

    public void initiateStage(RocketStage stage) {
        RocketStage previousStage = propulsionSystem.getCurrentStage();
        propulsionSystem.transitionToStage(stage);
        launched = true;

        notifyObservers(obs -> obs.onStageTransition(previousStage, stage));
    }

    public void updateMission(int seconds) {
        for (int i = 0; i < seconds; i++) {
            missionTime++;
            simulateOneSecond();

            if (checkMissionComplete()) {
                break;
            }
        }
    }

    private void simulateOneSecond() {
        RocketStage currentStage = propulsionSystem.getCurrentStage();

        if (currentStage == RocketStage.PRE_LAUNCH) return;

        // Consume fuel and update position
        fuelSystem.consumeFuel(currentStage.getFuelConsumptionRate());
        navigationSystem.updatePosition(
                currentStage.getAltitudeGainRate(),
                currentStage.getVelocityGainRate()
        );

        // Check for stage transitions
        checkStageTransitions();
    }

    private void checkStageTransitions() {
        RocketStage currentStage = propulsionSystem.getCurrentStage();

        if (currentStage == RocketStage.STAGE_1 && missionTime >= 120) {
            System.out.println("Stage 1 complete. Separating stage. Entering Stage 2.");
            initiateStage(RocketStage.STAGE_2);
        } else if (currentStage == RocketStage.STAGE_2 && navigationSystem.getAltitude() >= 400) {
            initiateStage(RocketStage.ORBITAL);
        }
    }

    private boolean checkMissionComplete() {
        if (fuelSystem.getFuelLevel() <= 0) {
            notifyObservers(obs -> obs.onMissionComplete(MissionResult.FUEL_FAILURE));
            return true;
        }

        if (propulsionSystem.getCurrentStage() == RocketStage.ORBITAL &&
                navigationSystem.getAltitude() >= 400) {
            notifyObservers(obs -> obs.onMissionComplete(MissionResult.SUCCESS));
            return true;
        }

        return false;
    }

    public TelemetryData getTelemetryData() {
        return new TelemetryData(
                fuelSystem.getFuelLevel(),
                navigationSystem.getAltitude(),
                navigationSystem.getVelocity(),
                propulsionSystem.getCurrentStage().getName()
        );
    }

    public boolean isLaunched() {
        return launched;
    }

    public int getMissionTime() {
        return missionTime;
    }

    private void notifyObservers(java.util.function.Consumer<MissionObserver> action) {
        observers.forEach(action);
    }
}
