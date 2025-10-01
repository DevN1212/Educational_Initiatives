package Task2.commands;

import Task2.controls.RocketVehicle;
import Task2.interfaces_imp.Command;
import Task2.commands.CommandResult;

/**
 * Command Pattern - Individual command implementations
 */
public class SystemCheckCommand implements Command {
    private final RocketVehicle rocket;

    public SystemCheckCommand(RocketVehicle rocket) {
        this.rocket = rocket;
    }

    @Override
    public CommandResult execute() {
        boolean allSystemsGo = rocket.performSystemChecks();
        String message = allSystemsGo ? "All systems are 'Go' for launch." : "System check failed!";
        return new CommandResult(allSystemsGo, message);
    }

    @Override
    public String getDescription() {
        return "Perform pre-launch system checks";
    }
}
