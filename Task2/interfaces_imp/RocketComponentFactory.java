package Task2.interfaces_imp;

import Task2.controls.NavigationSystem;
import Task2.controls.PropulsionSystem;
import Task2.interfaces_imp.FuelSystem;

/**
 * Factory Pattern - Interface for creating rocket components
 */
public interface RocketComponentFactory {
    FuelSystem createFuelSystem();

    NavigationSystem createNavigationSystem();

    PropulsionSystem createPropulsionSystem();
}
