package notifications;

public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "PUSH";
    }

    @Override
    public String deliver() {
        return "[PUSH] Device: " + recipient + " | Alert: " + message;
    }
}
