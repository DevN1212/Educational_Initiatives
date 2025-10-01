package Creational;

// Product
interface Notification {
    void notifyUser(String message);
}

// Concrete Products
class EmailNotification implements Notification {
    public void notifyUser(String message) {
        System.out.println("Sending EMAIL: " + message);
    }
}

class SmsNotification implements Notification {
    public void notifyUser(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

class PushNotification implements Notification {
    public void notifyUser(String message) {
        System.out.println("Sending PUSH: " + message);
    }
}

// Factory
class NotificationFactory {
    public static Notification createNotification(String type) {
        switch (type.toLowerCase()) {
            case "email": return new EmailNotification();
            case "sms": return new SmsNotification();
            case "push": return new PushNotification();
            default: throw new IllegalArgumentException("Unknown notification type");
        }
    }
}

// Demo
public class FactoryNotification {
    public static void main(String[] args) {
        Notification email = NotificationFactory.createNotification("email");
        email.notifyUser("Welcome to our platform!");

        Notification sms = NotificationFactory.createNotification("sms");
        sms.notifyUser("Your OTP is 1234");

        Notification push = NotificationFactory.createNotification("push");
        push.notifyUser("You have a new message");
    }
}

