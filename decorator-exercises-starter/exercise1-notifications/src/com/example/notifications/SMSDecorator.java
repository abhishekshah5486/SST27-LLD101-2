package com.example.notifications;

public class SMSDecorator extends NotifierDecorator{
    public SMSDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void notify(String text) {
        super.notify(text);
        System.out.println("Sending SMS: " + text);
    }
}