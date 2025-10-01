package Task2.controls;

import Task2.*;
import Task2.commands.CommandResult;
import Task2.commands.SystemCheckCommand;
import Task2.interfaces_imp.LaunchCommand;
import Task2.interfaces_imp.LaunchStrategy;
import Task2.interfaces_imp.MissionObserver;
import Task2.models.MissionResult;
import Task2.models.TelemetryData;
import Task2.states.*;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Mission Control - Application Service
 */
public class MissionControl implements MissionObserver {
    private final RocketVehicle rocket;
    private MissionState currentState;
    private final LaunchStrategy launchStrategy;
    private ScheduledExecutorService scheduler;
    private boolean missionComplete = false;
    private boolean updatesPaused = false;

    public MissionControl(RocketVehicle rocket, LaunchStrategy strategy) {
        this.rocket = rocket;
        this.launchStrategy = strategy;
        this.currentState = new PreLaunchState();
        this.rocket.addObserver(this);
    }

    public void processInput(String input) {
        if (input.equals("status")) {
            displayStatus();
            return;
        }

        if (input.equals("exit")) {
            shutdown();
            return;
        }

        currentState.handleInput(input, this);
    }

    public void pauseUpdates() {
        if (scheduler != null && !scheduler.isShutdown()) {
            updatesPaused = true;
            stopRealTimeUpdates();
            System.out.println("✋ Real-time updates PAUSED. Type 'resume' to continue, or use other commands.");
            System.out.println("Available commands: resume, fast_forward X, status, exit");
        }
    }

    public void resumeUpdates() {
        if (updatesPaused && !missionComplete) {
            updatesPaused = false;
            System.out.println(">  Real-time updates RESUMED.");
            startRealTimeUpdates();
        } else if (!updatesPaused) {
            System.out.println("Updates are already running.");
        }
    }

    public void executeSystemChecks() {
        System.out.println("Initiating pre-launch system checks...");
        CommandResult result = new SystemCheckCommand(rocket).execute();
        System.out.println(result.getMessage());

        if (result.isSuccess()) {
            transitionToState(new ChecksCompleteState());
        }
    }

    public void initiateLaunch() {
        CommandResult result = new LaunchCommand(rocket, launchStrategy).execute();
        if (result.isSuccess()) {
            transitionToState(new FlightState());
            startRealTimeUpdates();
        }
    }

    public void fastForward(int seconds) {
        if (!rocket.isLaunched()) {
            System.out.println("Cannot fast forward - mission not launched!");
            return;
        }

        System.out.println("Fast forwarding " + seconds + " seconds...");
        rocket.updateMission(seconds);
        displayTelemetry();
        System.out.println("Fast forward complete.");
    }

    private void startRealTimeUpdates() {
        scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(() -> {
            rocket.updateMission(1);
            System.out.println(); // New line before telemetry
            displayTelemetry();
            System.out.println("(Type 'pause' to pause updates, or any command)");
            System.out.print("Mission Control> ");
            System.out.flush();
        }, 3, 3, TimeUnit.SECONDS); // Updates every 3 seconds instead of 1
    }

    private void stopRealTimeUpdates() {
        if (scheduler != null && !scheduler.isShutdown()) {
            scheduler.shutdown();
        }
    }

    private void transitionToState(MissionState newState) {
        if (currentState.canTransitionTo(newState)) {
            currentState = newState;
        }
    }

    private void displayTelemetry() {
        System.out.println(rocket.getTelemetryData());
    }

    private void displayStatus() {
        TelemetryData data = rocket.getTelemetryData();
        System.out.println("=== MISSION STATUS ===");
        System.out.println("State: " + currentState.getStateName());
        System.out.println(data);
        System.out.println("Mission Time: " + rocket.getMissionTime() + " seconds");
        System.out.println("======================");
    }

    private void shutdown() {
        stopRealTimeUpdates();
        missionComplete = true;
        System.out.println("Mission Control shutting down...");
    }

    public boolean isMissionComplete() {
        return missionComplete;
    }

    @Override
    public void onMissionStateChange(MissionState state) {
        transitionToState(state);
    }

    @Override
    public void onStageTransition(RocketStage from, RocketStage to) {
        // Stage transitions already handled in rocket logic
    }


    @Override
    public void onMissionComplete(MissionResult result) {
        System.out.println(result.getDescription());
        transitionToState(new MissionCompleteState(result));
        stopRealTimeUpdates();
        missionComplete = true;
    }
}
