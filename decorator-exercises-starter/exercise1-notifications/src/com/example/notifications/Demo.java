package com.example.notifications;

/**
 * Starter demo that uses only the existing Email notifier.
 * TODOs guide you to add decorators and compose them.
 */
public class Demo {
    public static void main(String[] args) {
        Notifier base = new EmailNotifier("user@example.com");

        // Baseline behavior (already works)
        base.notify("Baseline email only.");

        // === YOUR TASKS ===
        // 1) Create a base decorator class: NotifierDecorator implements Notifier and wraps another Notifier.
        // 2) Create concrete decorators:
        //      - SmsDecorator (adds SMS send)
        //      - WhatsAppDecorator (adds WhatsApp send)
        //      - SlackDecorator (adds Slack send)
        // 3) Compose at runtime to achieve these combinations:
        //      a) Email + SMS
        //      b) Email + WhatsApp
        //      c) Email + Slack
        //      d) Email + WhatsApp + Slack
        //
        // a) Email + SMS
        Notifier emailSms = new SMSDecorator(base);
        emailSms.notify("Email + SMS");

        // b) Email + WhatsApp
        Notifier emailWhatsApp = new WhatsAppDecorator(base);
        emailWhatsApp.notify("Email + WhatsApp");

        // c) Email + Slack
        Notifier emailSlack = new SlackDecorator(base);
        emailSlack.notify("Email + Slack");

        // d) Email + WhatsApp + Slack
        Notifier emailWhatsAppSlack = new SlackDecorator(new WhatsAppDecorator(base));
        emailWhatsAppSlack.notify("Email + WhatsApp + Slack");
    }
}
