package org.example.builder;

public class Main {

    public static void main(String[] args) {

        Car car = new CarBuilder()
                .buildEngine("V8")
                .buildColor("Black")
                .buildSeats(5)
                .build();

        System.out.println(car);
    }
}