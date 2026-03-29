package org.example.chainofresponsibility;

public class Main {

    public static void main(String[] args) {
        Handler handler = new Repeater();

        handler.bind(new Taxi("А123ВС74"))
                .bind(new Taxi("В456ЕК74"))
                .bind(new Taxi("С789МР74"))
                .bind(new Taxi("Е321ОТ74"))
                .bind(new Taxi("К654АА74"))
                .bind(handler);

        Order order = new Order("№1");
        handler.handle(order);
    }
}
