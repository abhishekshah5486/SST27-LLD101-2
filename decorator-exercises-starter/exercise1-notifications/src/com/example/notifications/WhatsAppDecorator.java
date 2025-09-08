package com.example.notifications;

public class WhatsAppDecorator extends NotifierDecorator{
    public WhatsAppDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void notify(String text) {
        super.notify(text);
        System.out.println("Sending WhatsApp: " + text);
    }
}
