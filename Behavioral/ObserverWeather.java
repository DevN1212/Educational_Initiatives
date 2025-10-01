package Behavioral;

import java.util.*;

// Observer
interface WeatherObserver {
    void update(float temperature);
}

// Concrete Observer
class MobileApp implements WeatherObserver {
    private String appName;
    public MobileApp(String appName) { this.appName = appName; }
    public void update(float temperature) {
        System.out.println(appName + " shows updated temperature: " + temperature + "°C");
    }
}

// Subject
class WeatherStation {
    private List<WeatherObserver> observers = new ArrayList<>();
    private float temperature;

    public void addObserver(WeatherObserver o) { observers.add(o); }
    public void setTemperature(float temp) {
        this.temperature = temp;
        notifyObservers();
    }
    private void notifyObservers() {
        for (WeatherObserver o : observers) {
            o.update(temperature);
        }
    }
}

// Demo
public class ObserverWeather {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();
        station.addObserver(new MobileApp("WeatherNow"));
        station.addObserver(new MobileApp("Weather360"));

        station.setTemperature(28.5f);
        station.setTemperature(30.2f);
    }
}
