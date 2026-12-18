package task6;

public class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        if (message == null) {
            System.out.println("The message should not be empty");
            return;
        }
        System.out.println("Email notification \n"+message);
    }
}
