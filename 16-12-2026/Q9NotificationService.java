import java.util.List;

public class Q9NotificationService {
    static abstract class Notification {
        String recipient, message;
        Notification(String recipient, String message) { this.recipient = recipient; this.message = message; }
        abstract Notification copy();
        abstract void send();
    }
    static class EmailNotification extends Notification {
        String subject; boolean hasAttachment;
        EmailNotification(String recipient, String message, String subject, boolean hasAttachment) {
            super(recipient, message); this.subject = subject; this.hasAttachment = hasAttachment;
        }
        EmailNotification(EmailNotification other) { this(other.recipient, other.message, other.subject, other.hasAttachment); }
        @Override Notification copy() { return new EmailNotification(this); }
        @Override void send() { System.out.printf("Email to %s, subject %s, attachment %s: %s%n", recipient, subject, hasAttachment, message); }
    }
    static class SMSNotification extends Notification {
        String phoneNumber; int characterLimit;
        SMSNotification(String recipient, String message, String phoneNumber, int characterLimit) {
            super(recipient, message); this.phoneNumber = phoneNumber;
            if (characterLimit < 0) throw new IllegalArgumentException("Negative limit");
            this.characterLimit = characterLimit;
        }
        SMSNotification(SMSNotification other) { this(other.recipient, other.message, other.phoneNumber, other.characterLimit); }
        @Override Notification copy() { return new SMSNotification(this); }
        @Override void send() {
            String sent = message.length() > characterLimit ? message.substring(0, characterLimit) : message;
            System.out.printf("SMS to %s (%s): %s%n", recipient, phoneNumber, sent);
        }
    }
    static class PushNotification extends Notification {
        String deviceId, priority;
        PushNotification(String recipient, String message, String deviceId, String priority) {
            super(recipient, message); this.deviceId = deviceId; this.priority = priority;
        }
        PushNotification(PushNotification other) { this(other.recipient, other.message, other.deviceId, other.priority); }
        @Override Notification copy() { return new PushNotification(this); }
        @Override void send() { System.out.printf("Push to %s (%s), priority %s: %s%n", recipient, deviceId, priority, message); }
    }
    public static void main(String[] args) {
        String message = "Your order has been shipped today.";
        List<Notification> channels = List.of(
            new EmailNotification("Asha", message, "Order update", false),
            new SMSNotification("Asha", message, "+919876543210", 20),
            new PushNotification("Asha", message, "device-1", "high"));
        for (Notification channel : channels) { channel.send(); channel.copy().send(); }
    }
}
