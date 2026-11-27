import notifications.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class NotificationTest {

    @Test
    void factoryCreatesExpectedSubclasses() {
        assertInstanceOf(EmailNotification.class, NotificationFactory.create("email", "a@b.com", "Hi"));
        assertInstanceOf(SmsNotification.class, NotificationFactory.create("SMS", "+38000", "Hi"));
        assertInstanceOf(PushNotification.class, NotificationFactory.create("Push", "dev1", "Hi"));
    }

    @Test
    void polymorphicDeliveryMatchesChannel() {
        List<Notification> notifications = List.of(
                NotificationFactory.create("email", "a@b.com", "Msg"),
                NotificationFactory.create("sms", "123", "Msg"),
                NotificationFactory.create("push", "dev", "Msg")
        );

        List<String> results = notifications.stream().map(Deliverable::deliver).toList();
        assertTrue(results.get(0).startsWith("[EMAIL]"));
        assertTrue(results.get(1).startsWith("[SMS]"));
        assertTrue(results.get(2).startsWith("[PUSH]"));
    }

    @Test
    void defaultMethodOverriddenOnlyInEmail() {
        Notification email = NotificationFactory.create("email", "a@b.com", "Msg");
        Notification sms = NotificationFactory.create("sms", "123", "Msg");
        Notification push = NotificationFactory.create("push", "dev", "Msg");

        assertEquals("HTML / Rich text", email.getFormatInfo());
        assertEquals("Plain text", sms.getFormatInfo());
        assertEquals("Plain text", push.getFormatInfo());
    }

    @Test
    void factoryThrowsOnUnknownOrNullType() {
        assertThrows(IllegalArgumentException.class, () -> NotificationFactory.create("fax", "123", "Msg"));
        assertThrows(IllegalArgumentException.class, () -> NotificationFactory.create(null, "123", "Msg"));
    }

    @Test
    void constructorThrowsOnBlankArguments() {
        assertThrows(IllegalArgumentException.class, () -> NotificationFactory.create("sms", "   ", "Msg"));
        assertThrows(IllegalArgumentException.class, () -> NotificationFactory.create("push", "dev", ""));
        assertThrows(IllegalArgumentException.class, () -> NotificationFactory.create("email", null, "Msg"));
    }
}
