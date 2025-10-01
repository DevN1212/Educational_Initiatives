package Task2.interfaces_imp;

import Task2.controls.NavigationSystem;
import Task2.controls.PropulsionSystem;
import Task2.interfaces_imp.FuelSystem;
import Task2.interfaces_imp.RocketComponentFactory;

/**
 * Factory Pattern - Creates rocket components
 */
public class StandardRocketFactory implements RocketComponentFactory {
    @Override
    public FuelSystem createFuelSystem() {
        return new FuelSystem();
    }

    @Override
    public NavigationSystem createNavigationSystem() {
        return new NavigationSystem();
    }

    @Override
    public PropulsionSystem createPropulsionSystem() {
        return new PropulsionSystem();
    }
}
