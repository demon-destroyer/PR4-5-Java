package notifications;

public class EmailNotification extends Notification {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public String deliver() {
        return "[EMAIL] To: " + recipient + " | Body: " + message;
    }

    // Перевизначення default-методу: на відміну від SMS/Push, email підтримує HTML-розмітку
    @Override
    public String getFormatInfo() {
        return "HTML / Rich text";
    }
}
