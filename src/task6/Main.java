package task6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Notification[] notifications = {
                new EmailNotification(),
                new SmsNotification(),
                new PushNotification(),
                new TelegramNotification()
        };
        getChoice();
    }

    public static void getChoice() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose one 1-Email, 2-SMS, 3-Push, 4-Telegram:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Mesajı daxil edin: ");
        String message = scanner.nextLine();
        switch (choice) {
            case 1:
                new EmailNotification().send(message);
                break;
            case 2:
                new SmsNotification().send(message);
                break;
            case 3:
                new PushNotification().send(message);
                break;
            case 4:
                new TelegramNotification().send(message);
                break;
            default:
                System.out.println("Yanlış seçim etdiniz.");
        }
    }
}
