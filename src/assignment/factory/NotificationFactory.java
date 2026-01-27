package assignment.factory;

public class NotificationFactory {
    public static Notification  getNotification(String notificationType){
        if(notificationType== null){
            return null;
        } else if (notificationType.equalsIgnoreCase("email")) {
            return new EmailNotification();
        } else if (notificationType.equalsIgnoreCase("push")) {
            return new PushNotification();

        } else if (notificationType.equalsIgnoreCase("sms")) {
            return new SmsNotification();

        }
        return null;
    }
}
