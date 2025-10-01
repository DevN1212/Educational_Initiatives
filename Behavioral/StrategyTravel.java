package Behavioral;

// Strategy Interface
interface RouteStrategy {
    void buildRoute(String from, String to);
}

// Concrete Strategies
class FastestRoute implements RouteStrategy {
    public void buildRoute(String from, String to) {
        System.out.println("Building fastest route from " + from + " to " + to);
    }
}

class ShortestRoute implements RouteStrategy {
    public void buildRoute(String from, String to) {
        System.out.println("Building shortest route from " + from + " to " + to);
    }
}

class CheapestRoute implements RouteStrategy {
    public void buildRoute(String from, String to) {
        System.out.println("Building cheapest route from " + from + " to " + to);
    }
}

// Context
class NavigationApp {
    private RouteStrategy strategy;
    public void setStrategy(RouteStrategy strategy) {
        this.strategy = strategy;
    }
    public void navigate(String from, String to) {
        strategy.buildRoute(from, to);
    }
}

// Demo
public class StrategyTravel {
    public static void main(String[] args) {
        NavigationApp app = new NavigationApp();

        app.setStrategy(new FastestRoute());
        app.navigate("Delhi", "Mumbai");

        app.setStrategy(new ShortestRoute());
        app.navigate("Delhi", "Mumbai");

        app.setStrategy(new CheapestRoute());
        app.navigate("Delhi", "Mumbai");
    }
}
