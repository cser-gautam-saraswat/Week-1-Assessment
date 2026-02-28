package Task3;

public class JavaApp {

    public void execute() {

        MobilePhone phone = new MobilePhone(50);

        phone.chargeBattery(30);
        phone.useBattery(20);

        phone.displayBatteryLevel();

    }

}
