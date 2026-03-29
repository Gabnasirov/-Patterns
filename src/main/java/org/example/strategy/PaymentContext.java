package org.example.strategy;

public class PaymentContext {

    private Strategy strategy;

    public PaymentContext(Strategy strategy) {
        this.strategy = strategy;
    }

    public void executePayment(int amount) {
        strategy.pay(amount);
    }
}