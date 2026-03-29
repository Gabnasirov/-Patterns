package org.example.strategy;

public class Main {

    public static void main(String[] args) {

        PaymentContext context = new PaymentContext(new CardPayment());
        context.executePayment(100);

        context = new PaymentContext(new FPSPayment());
        context.executePayment(200);
    }
}
