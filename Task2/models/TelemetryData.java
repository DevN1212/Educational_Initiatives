package Task2.models;

/**
 * Immutable value object for rocket telemetry data
 */
public final class TelemetryData {
    private final double fuel;
    private final double altitude;
    private final double velocity;
    private final long timestamp;
    private final String stage;

    public TelemetryData(double fuel, double altitude, double velocity, String stage) {
        this.fuel = Math.max(0, fuel);
        this.altitude = Math.max(0, altitude);
        this.velocity = Math.max(0, velocity);
        this.stage = stage;
        this.timestamp = System.currentTimeMillis();
    }

    public double getFuel() {
        return fuel;
    }

    public double getAltitude() {
        return altitude;
    }

    public double getVelocity() {
        return velocity;
    }

    public String getStage() {
        return stage;
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return String.format("Stage: %s, Fuel: %.1f%%, Altitude: %.1f km, Speed: %.0f km/h",
                stage, fuel, altitude, velocity);
    }
}
