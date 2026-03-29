package org.example.strategy;

public class FPSPayment implements Strategy {

    @Override
    public void pay(int amount) {
        System.out.println("Оплата через СБП: " + amount
        );
    }
}
