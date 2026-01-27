package assignment.factory;

public class EmailNotification implements Notification{

    @Override
    public void sendNotification() {
        System.out.println("email notification alert");
    }
}
