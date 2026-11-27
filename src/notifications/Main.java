package notifications;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Notification> queue = List.of(
                NotificationFactory.create("email", "user@example.com", "Welcome!"),
                NotificationFactory.create("sms", "+380991112233", "Code: 4821"),
                NotificationFactory.create("push", "device_token_7", "New login detected")
        );

        // Поліморфна обробка колекції базового типу
        for (Notification n : queue) {
            System.out.println(n.deliver() + " | Format: " + n.getFormatInfo());
        }
    }
}
