package org.example;
import Creators.EmailFactory;
import Creators.NotificationFactory;
import Creators.PushFactory;
import Creators.SMSFactory;

public class Main {
    public static void main(String[] args) {

        NotificationFactory emailFactory = new EmailFactory();
        emailFactory.notify("Bem vindo ao sistema");

        NotificationFactory smsFactory = new SMSFactory();
        smsFactory.notify("Seu codigo de verificacao ee 1234");

        NotificationFactory pushFactory = new PushFactory();
        pushFactory.notify("Voce tem uma nova notificacaos");
    }
}