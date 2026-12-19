package task8;

public class SmartLight implements Adjustable, Connectable, Switchable {
    boolean isOn = false;
    boolean isConnected = false;
    int level;

    @Override
    public void setLevel(int level) {
        if (!isOn) {
            System.out.println("Turn on SmartLight firstly.");
            return;
        }
        if (level < 0 || level > 100) {
            System.out.println("Level must be between 0 and 100.");
            return;
        }
        this.level = level;
        System.out.println("SmartLight brightness set to " + this.level);
    }

    @Override
    public void connectToWifi() {
        if (!isOn) {
            System.out.println("Turn on SmartLight firstly.");
            return;
        }
        if (isConnected) {
            System.out.println("SmartLight is already connected to wifi.");
            return;
        }
        isConnected = true;
        System.out.println("SmartLight connected to wifi.");
    }

    @Override
    public void disconnectFromWifi() {
        if (!isConnected) {
            System.out.println("SmartLight is already disconnected from" +
                    "" +
                    " wifi.");
            return;
        }
        isConnected = false;
        System.out.println("SmartLight disconnected from wifi.");
    }

    @Override
    public void turnOn() {
        if (isOn) {
            System.out.println("SmartLight already switched on.");
            return;
        }
        isOn = true;
        System.out.println("SmartLight turned on.");
    }

    @Override
    public void turnOff() {
        if (!isOn) {
            System.out.println("Light already switched off.");
            return;
        }
        isOn = false;
        isConnected = false;
        System.out.println("Light turned off.");
    }
}
