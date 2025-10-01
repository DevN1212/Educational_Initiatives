package Task2.models;

/**
 * Mission result enumeration
 */
public enum MissionResult {
    SUCCESS("Mission Successful - Orbit Achieved!"),
    FUEL_FAILURE("Mission Failed due to insufficient fuel"),
    SYSTEM_FAILURE("Mission Failed due to system malfunction"),
    ABORTED("Mission Aborted by Mission Control");

    private final String description;

    MissionResult(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
