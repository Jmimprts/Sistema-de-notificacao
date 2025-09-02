package Creators;
import interfaces.Notification;
import Products.EmailNotification;

public class EmailFactory extends NotificationFactory {
    @Override
    protected Notification createNotification() {
        return new EmailNotification();
    }
}
