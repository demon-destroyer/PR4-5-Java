package notifications;

public abstract class Notification implements Deliverable {
    protected final String recipient;
    protected final String message;

    protected Notification(String recipient, String message) {
        if (recipient == null || recipient.isBlank() || message == null || message.isBlank()) {
            throw new IllegalArgumentException("Recipient and message cannot be blank");
        }
        this.recipient = recipient;
        this.message = message;
    }

    public abstract String getChannel();
}
