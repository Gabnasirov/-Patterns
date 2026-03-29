package org.example.proxy;

public class ProxyVideoService implements VideoService {

    private RealVideoService realService = new RealVideoService();
    private boolean isPremiumUser;

    public ProxyVideoService(boolean isPremiumUser) {
        this.isPremiumUser = isPremiumUser;
    }

    @Override
    public void watchVideo(String title) {
        if (isPremiumUser) {
            realService.watchVideo(title);
        } else {
            System.out.println("Доступ запрещен. Нужна премиум подписка.");
        }
    }
}
