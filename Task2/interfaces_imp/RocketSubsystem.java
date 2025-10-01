package Task2.interfaces_imp;

/**
 * Rocket subsystem - Single Responsibility Principle
 */
public abstract class RocketSubsystem {
    protected boolean operational = true;
    protected final String systemName;

    public RocketSubsystem(String systemName) {
        this.systemName = systemName;
    }

    public abstract boolean performSystemCheck();

    public boolean isOperational() {
        return operational;
    }

    public String getSystemName() {
        return systemName;
    }
}
