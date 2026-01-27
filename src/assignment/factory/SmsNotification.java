package assignment.factory;

public class SmsNotification implements Notification{
    @Override
    public void sendNotification() {
        System.out.println("sms notification alert ");
    }
}
