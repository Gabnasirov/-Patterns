package org.example.adapter;

public class Main {

    public static void main(String[] args) {

        FahrenheitSensor sensor = new FahrenheitSensor();

        Temperature adapter = new TemperatureAdapter(sensor);

        System.out.println("Температура: " + adapter.getTemperatureInCelsius() + " °C");
    }
}
