package Task2;

import Task2.controls.MissionControl;
import Task2.controls.RocketVehicle;
import Task2.interfaces_imp.LaunchStrategy;
import Task2.interfaces_imp.RocketComponentFactory;
import Task2.interfaces_imp.StandardLaunchStrategy;
import Task2.interfaces_imp.StandardRocketFactory;

import java.util.*;

public class RocketLaunchSimulator {
    public static void main(String[] args) {
        // Dependency Injection at composition root
        RocketComponentFactory factory = new StandardRocketFactory();
        RocketVehicle rocket = new RocketVehicle(factory);
        LaunchStrategy strategy = new StandardLaunchStrategy();
        MissionControl missionControl = new MissionControl(rocket, strategy);

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ENTERPRISE ROCKET LAUNCH SIMULATOR ===");
        System.out.println("Mission Control System v2.0");
        System.out.println();
        System.out.println("Commands: start_checks, launch, fast_forward X, status, exit");
        System.out.println("During flight: pause, resume, fast_forward X, status");
        System.out.println("💡 Tip: Use 'pause' command if you need time to type longer commands!");
        System.out.println();

        while (!missionControl.isMissionComplete()) {
            System.out.print("Mission Control> ");
            System.out.flush(); // Ensure prompt is displayed

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                missionControl.processInput(input);
            }
        }

        scanner.close();
        System.out.println("Mission Control terminated.");
    }
}