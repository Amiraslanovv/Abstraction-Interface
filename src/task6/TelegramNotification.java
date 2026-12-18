package task6;

public class TelegramNotification implements Notification {
    @Override
    public void send(String message) {
        if (message == null || message.isBlank()) {
            System.out.println("The message should not be empty");
            return;
        }
        System.out.println("Telegram notification \n" + message);
    }
}
