package spartan.example.Design.Patterns.Strategy;

import java.util.List;

interface NotificationStrategy { void send(String message); }

class SmsNotification implements NotificationStrategy {
    public void send(String message) { System.out.println("SMS: " + message); }
}

class EmailNotification implements NotificationStrategy {
    public void send(String message) { System.out.println("Email: " + message); }
}

class PushNotification implements NotificationStrategy {
    public void send(String message) { System.out.println("Push: " + message); }
}

class WhatsAppNotification implements NotificationStrategy {
    public void send(String message) { System.out.println("WhatsApp: " + message); }
}

public class NotificationDemo {
    public static void main(String[] args) {
        List<NotificationStrategy> preferences = List.of(
                new SmsNotification(), new EmailNotification(),
                new PushNotification(), new WhatsAppNotification());
        preferences.forEach(p -> p.send("Your order has shipped"));
    }
}
