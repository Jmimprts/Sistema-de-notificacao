package Creators;

import interfaces.Notification;

public abstract class NotificationFactory {
    protected abstract Notification createNotification();
    public void notify(String message) {
        Notification notification = createNotification();
        notification.send(message);
    }
}