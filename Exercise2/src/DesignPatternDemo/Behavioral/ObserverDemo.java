package DesignPatternDemo.Behavioral;

import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(String message);
}

class WeatherStation {
    private List<Observer> observers = new ArrayList<>();
    private String weather;

    public void addObserver(Observer obs) {
        observers.add(obs);
    }

    public void setWeather(String weather) {
        this.weather = weather;
        notifyObservers();
    }

    private void notifyObservers() {
        for (Observer obs : observers) {
            obs.update("Weather updated: " + weather);
        }
    }
}

public class ObserverDemo {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();

        Observer phoneDisplay = msg -> System.out.println("Phone: " + msg);
        Observer tvDisplay = msg -> System.out.println("TV: " + msg);

        station.addObserver(phoneDisplay);
        station.addObserver(tvDisplay);

        station.setWeather("Sunny");
    }
}
