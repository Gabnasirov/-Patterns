package org.example.builder;

public class CarBuilder {

    private Car car = new Car();

    public CarBuilder buildEngine(String engine) {
        car.setEngine(engine);
        return this;
    }

    public CarBuilder buildColor(String color) {
        car.setColor(color);
        return this;
    }

    public CarBuilder buildSeats(int seats) {
        car.setSeats(seats);
        return this;
    }

    public Car build() {
        return car;
    }
}
