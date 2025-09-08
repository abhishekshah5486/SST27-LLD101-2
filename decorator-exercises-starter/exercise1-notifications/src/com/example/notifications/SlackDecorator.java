package com.example.notifications;

public class SlackDecorator extends NotifierDecorator{
    public SlackDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void notify(String text) {
        super.notify(text);
        System.out.println("Sending Slack: " + text);
    }
    
}