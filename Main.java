import java.util.Scanner;

class Sensor {

    protected String sensorName;

    public Sensor(String sensorName) {
        this.sensorName = sensorName;
    }

    public void activate() {
        System.out.println(sensorName + " is now active.");
    }
}

class MotionSensor extends Sensor {

    private boolean motionDetected;

    public MotionSensor(boolean motionDetected) {
        super("Motion Sensor");
        this.motionDetected = motionDetected;
    }

    @Override
    public void activate() {

        if (motionDetected) {
            System.out.println("👀 Motion detected! Lights ON.");
        } else {
            System.out.println("No motion. Lights OFF.");
        }
    }
}

class TemperatureSensor extends Sensor {

    private int temperature;

    public TemperatureSensor(int temperature) {
        super("Temperature Sensor");
        this.temperature = temperature;
    }

    @Override
    public void activate() {

        if (temperature < 20) {
            System.out.println("🌡️ Temperature low. AC ON.");
        } else {
            System.out.println("Temperature normal. AC OFF.");
        }
    }
}

class PasswordManager {

    private String savedPassword;

    public PasswordManager(String savedPassword) {
        this.savedPassword = savedPassword;
    }

    public boolean verifyPassword() {

        Scanner sc = new Scanner(System.in);
        int attempts = 0;

        while (attempts < 3) {

            System.out.print("Enter password: ");
            String enteredPassword = sc.nextLine();

            if (enteredPassword.equals(savedPassword)) {

                System.out.println("✅ Password correct. Room unlocked!");
                return true;

            } else {

                attempts++;
                System.out.println("❌ Wrong password. Attempts left: " + (3 - attempts));
            }
        }

        System.out.println("🚨 Alarm triggered! Message sent to owner.");
        return false;
    }
}

public class Main {

    public static void main(String[] args) {

        System.out.println("------ Smart Room Security System ------");

        PasswordManager passwordSystem = new PasswordManager("1s234");

        if (passwordSystem.verifyPassword()) {

            Sensor roomMotionSensor = new MotionSensor(false);
            Sensor roomTemperatureSensor = new TemperatureSensor(18);

            System.out.println("\nActivating room systems...\n");

            roomMotionSensor.activate();
            roomTemperatureSensor.activate();
        }
    }
}
