package com.ftjava.lab02;

/** Caller showing the creation logic smell. */
public class OrderNotifier {
    public String notifyCustomer(String preferredChannel, String to, String msg) {
        NotificationSender sender;
        if (preferredChannel.equals("EMAIL")) {
            sender = new NotificationSender("EMAIL", "smtp.local", 25, null);
        } else if (preferredChannel.equals("SMS")) {
            sender = new NotificationSender("SMS", null, 0, "sms-secret-key");
        } else {
            sender = new NotificationSender("SLACK", "hooks.slack.local", 443, null);
        }
        return sender.send(to, msg);
    }
}
