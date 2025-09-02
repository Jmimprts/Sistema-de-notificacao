package Creators;

import interfaces.Notification;
import Products.SMSNotification;

public class SMSFactory extends NotificationFactory {
    @Override
    protected Notification createNotification() {
        return new SMSNotification();
    }
}