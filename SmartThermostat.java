
public class SmartThermostat {
    public static void main(String[] args) {

        char season = 'S';
        double temp = 26;
        String mode;
        double targetTemp;

        if (season == 'S') {
            if (temp > 28) {
                mode = "High Cool";
                targetTemp = 22;
            } else if (temp >= 23) {
                mode = "Eco Cool";
                targetTemp = 24;
            } else {
                mode = "Fan Only";
                targetTemp = temp;
            }

            System.out.println("Season: Summer | Temp: " + temp + " C -> Mode: " + mode);
            System.out.println("Recommended Target Temperature: " + targetTemp + " C");

        } else if (season == 'W') {
            if (temp < 16) {
                mode = "High Heat";
                targetTemp = 22;
            } else if (temp <= 22) {
                mode = "Eco Heat";
                targetTemp = 20;
            } else {
                mode = "Fan Only";
                targetTemp = temp;
            }

            System.out.println("Season: Winter | Temp: " + temp + " C -> Mode: " + mode);
            System.out.println("Recommended Target Temperature: " + targetTemp + " C");

        } else {
            System.out.println("Invalid Season");
        }
    }
}
