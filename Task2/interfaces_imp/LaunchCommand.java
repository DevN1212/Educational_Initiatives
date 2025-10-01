package Task2.interfaces_imp;

import Task2.controls.RocketVehicle;
import Task2.commands.CommandResult;

public class LaunchCommand implements Command {
    private final RocketVehicle rocket;
    private final LaunchStrategy strategy;

    public LaunchCommand(RocketVehicle rocket, LaunchStrategy strategy) {
        this.rocket = rocket;
        this.strategy = strategy;
    }

    @Override
    public CommandResult execute() {
        strategy.executeLaunch(rocket);
        return CommandResult.success("Launch initiated successfully");
    }

    @Override
    public String getDescription() {
        return "Initiate rocket launch using " + strategy.getStrategyName();
    }
}
