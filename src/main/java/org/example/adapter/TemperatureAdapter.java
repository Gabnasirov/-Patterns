package org.example.adapter;

public class TemperatureAdapter implements Temperature {

    private FahrenheitSensor sensor;

    public TemperatureAdapter(FahrenheitSensor sensor) {
        this.sensor = sensor;
    }

    @Override
    public double getTemperatureInCelsius() {
        double fahrenheit = sensor.getTemperature();
        return (fahrenheit - 32) * 5 / 9;
    }
}
