package assignment.factory;

public class PushNotification implements Notification {
    @Override
    public void sendNotification() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("push notification alert ");
    }
}
