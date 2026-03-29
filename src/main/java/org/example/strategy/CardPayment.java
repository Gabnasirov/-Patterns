package org.example.strategy;

public class CardPayment implements Strategy {

    @Override
    public void pay(int amount) {
        System.out.println("Оплата картой: " + amount);
    }
}
