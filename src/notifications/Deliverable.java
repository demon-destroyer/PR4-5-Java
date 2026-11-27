package notifications;

public interface Deliverable {
    String deliver();

    // Метод за замовчуванням для базового формату повідомлень
    default String getFormatInfo() {
        return "Plain text";
    }
}
