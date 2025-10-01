package Task2.states;

/**
 * Rocket Stage enumeration with associated parameters
 */
public enum RocketStage {
    PRE_LAUNCH("Pre-Launch", 0, 0, 0, 0),
    STAGE_1("Stage 1", 0.7, 1.5, 150, 120),
    STAGE_2("Stage 2", 0.2, 1.0, 80, 300),
    ORBITAL("Orbital", 0.05, 0.1, 10, Integer.MAX_VALUE);

    private final String name;
    private final double fuelConsumptionRate;
    private final double altitudeGainRate;
    private final double velocityGainRate;
    private final int maxDuration;

    RocketStage(String name, double fuelRate, double altRate, double velRate, int duration) {
        this.name = name;
        this.fuelConsumptionRate = fuelRate;
        this.altitudeGainRate = altRate;
        this.velocityGainRate = velRate;
        this.maxDuration = duration;
    }

    public String getName() {
        return name;
    }

    public double getFuelConsumptionRate() {
        return fuelConsumptionRate;
    }

    public double getAltitudeGainRate() {
        return altitudeGainRate;
    }

    public double getVelocityGainRate() {
        return velocityGainRate;
    }

    public int getMaxDuration() {
        return maxDuration;
    }
}
