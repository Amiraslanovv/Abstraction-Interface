package task8;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SmartLight smartLight = new SmartLight();
        SmartTV smartTV = new SmartTV();
        SmartFan smartFan = new SmartFan();

        smartLight.turnOn();
        smartLight.connectToWifi();
        smartLight.setLevel(70);
        smartLight.setLevel(150);
        smartLight.disconnectFromWifi();
        smartLight.turnOff();
        System.out.println("--------------------");
        smartTV.turnOn();
        smartTV.connectToWifi();
        smartTV.disconnectFromWifi();
        smartTV.turnOff();
        System.out.println("--------------------");
        smartFan.turnOn();
        smartFan.setLevel(40);
        smartFan.setLevel(-10);
        smartFan.turnOff();
        System.out.println("--------------------");

        getChoice(smartLight, smartTV, smartFan);
    }

    public static void getChoice(SmartLight smartLight, SmartTV smartTV, SmartFan smartFan) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Choose a device:" +
                    "\n1-SmartLight" +
                    "\n2-SmartTV" +
                    "\n3-SmartFan" +
                    "\n0-Exit");
            int deviceChoice = scanner.nextInt();
            if (deviceChoice == 0) {
                break;
            }
            switch (deviceChoice) {
                case 1:
                    System.out.println("1-Turn On" +
                            "\n2-Turn Off" +
                            "\n3-Connect to Wifi" +
                            "\n4-Disconnect from Wifi" +
                            "\n5-Set Level");
                    int lightChoice = scanner.nextInt();
                    switch (lightChoice) {
                        case 1:
                            smartLight.turnOn();
                            break;
                        case 2:
                            smartLight.turnOff();
                            break;
                        case 3:
                            smartLight.connectToWifi();
                            break;
                        case 4:
                            smartLight.disconnectFromWifi();
                            break;
                        case 5:
                            System.out.print("Enter level (0-100): ");
                            smartLight.setLevel(scanner.nextInt());
                            break;
                        default:
                            System.out.println("Invalid choice.");
                    }
                    break;
                case 2:
                    System.out.println("1-Turn On" +
                            "\n2-Turn Off" +
                            "\n3-Connect to Wifi" +
                            "\n4-Disconnect from Wifi");
                    int tvChoice = scanner.nextInt();
                    switch (tvChoice) {
                        case 1:
                            smartTV.turnOn();
                            break;
                        case 2:
                            smartTV.turnOff();
                            break;
                        case 3:
                            smartTV.connectToWifi();
                            break;
                        case 4:
                            smartTV.disconnectFromWifi();
                            break;
                        default:
                            System.out.println("Invalid choice.");
                    }
                    break;
                case 3:
                    System.out.println("1-Turn On" +
                            "\n2-Turn Off" +
                            "\n3-Set Level");
                    int fanChoice = scanner.nextInt();
                    switch (fanChoice) {
                        case 1:
                            smartFan.turnOn();
                            break;
                        case 2:
                            smartFan.turnOff();
                            break;
                        case 3:
                            System.out.print("Enter level (0-100): ");
                            smartFan.setLevel(scanner.nextInt());
                            break;
                        default:
                            System.out.println("Invalid choice.");
                    }
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
            System.out.println("--------------------");
        }
        scanner.close();
    }
}