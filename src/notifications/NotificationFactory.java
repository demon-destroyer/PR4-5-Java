package notifications;

public class NotificationFactory {
    public static Notification create(String type, String recipient, String message) {
        if (type == null) {
            throw new IllegalArgumentException("Notification type cannot be null");
        }
        return switch (type.trim().toUpperCase()) {
            case "EMAIL" -> new EmailNotification(recipient, message);
            case "SMS" -> new SmsNotification(recipient, message);
            case "PUSH" -> new PushNotification(recipient, message);
            default -> throw new IllegalArgumentException("Unknown type: " + type);
        };
    }
}
