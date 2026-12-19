package task8;

public class SmartTV implements Switchable, Connectable {
    boolean isConnected = false;
    boolean isOn = false;

    @Override
    public void connectToWifi() {
        if (!isOn) {
            System.out.println("Turn on SmartTV firstly.");
            return;
        }
        if (isConnected) {
            System.out.println("SmartTV already connected to wifi.");
            return;
        }
        isConnected = true;
        System.out.println("SmartTV connected to wifi.");
    }

    @Override
    public void disconnectFromWifi() {
        if (!isConnected) {
            System.out.println("SmartTV already disconnected from wifi.");
            return;
        }
        isConnected = false;
        System.out.println("SmartTV disconnected from wifi.");
    }

    @Override
    public void turnOn() {
        if (isOn) {
            System.out.println("SmartTV already turned on.");
            return;
        }
        isOn = true;
        System.out.println("SmartTV turned on.");
    }

    @Override
    public void turnOff() {
        if (!isOn) {
            System.out.println("SmartTV already turned off.");
            return;
        }
        isOn = false;
        isConnected = false;
        System.out.println("SmartTV turned off.");
    }
}
