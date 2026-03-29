package org.example.proxy;

public class Main {

    public static void main(String[] args) {

        VideoService user1 = new ProxyVideoService(false);
        user1.watchVideo("Начало");

        VideoService user2 = new ProxyVideoService(true);
        user2.watchVideo("Интерстеллар");
    }
}
