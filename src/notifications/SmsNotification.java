package notifications;

public class SmsNotification extends Notification {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public String deliver() {
        return "[SMS] To: " + recipient + " | Text: " + message;
    }
}
