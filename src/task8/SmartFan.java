package task8;

public class SmartFan implements Switchable, Adjustable {
    protected boolean isOn;
    protected int level;

    @Override
    public void turnOn() {
        if (isOn) {
            System.out.println("SmartFan is already on.");
            return;
        }
        isOn = true;
        System.out.println("SmartFan turned on.");
    }

    @Override
    public void turnOff() {
        if (!isOn) {
            System.out.println("SmartFan is already off.");
            return;
        }
        isOn = false;
        System.out.println("SmartFan turned off.");
    }

    @Override
    public void setLevel(int level) {
        if (!isOn) {
            System.out.println("Turn on SmartFan first.");
            return;
        }
        if (level < 0 || level > 100) {
            System.out.println("Level must be between 0 and 100.");
            return;
        }
        this.level = level;
        System.out.println("SmartFan speed set to " + this.level + "%.");
    }
}