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
        for (Notification notification : notifications) {
            notification.send("Hello World!");
        }
        System.out.println("--------------------");
        getChoice(notifications);
    }

    public static void getChoice(Notification[] notifications) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose one of Them:" +
                "\n1-Email" +
                "\n2-SMS" +
                "\n3-Push" +
                "\n4-Telegram");
        int choice = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter the message: ");
        String message = scanner.nextLine();
        switch (choice) {
            case 1:
                notifications[0].send(message);
                break;
            case 2:
                notifications[1].send(message);
                break;
            case 3:
                notifications[2].send(message);
                break;
            case 4:
                notifications[3].send(message);
                break;
            default:
                System.out.println("Invalid choice.");
        }
        scanner.close();
    }
}
