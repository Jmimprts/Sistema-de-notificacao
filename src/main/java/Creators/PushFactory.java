package Creators;

import Products.PushNotification;
import interfaces.Notification;

public class PushFactory extends NotificationFactory {
    @Override
    protected Notification createNotification() {
        return new PushNotification();
    }
}
