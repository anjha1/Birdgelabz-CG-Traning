package Day3;

import java.util.*;

public class Smart_Thermostat_Seasonal_Energy_Mode_Selector {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S/W): ");
        char season = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Room Temperature: ");
        double temp = sc.nextDouble();

        String seasonName;
        String mode;
        int targetTemp;

        if (season == 'S') {
            seasonName = "Summer";
            targetTemp = 24;

            if (temp > 28) {
                mode = "High Cool";
            } else if (temp >= 23) {
                mode = "Eco Cool";
            } else {
                mode = "Fan Only";
            }

        } else if (season == 'W') {
            seasonName = "Winter";
            targetTemp = 20;

            if (temp < 16) {
                mode = "High Heat";
            } else if (temp <= 22) {
                mode = "Eco Heat";
            } else {
                mode = "Fan Only";
            }

        } else {
            System.out.println("Invalid Season!");
            sc.close();
            return;
        }

        System.out.println("Season: " + seasonName + " | Temp: " + temp + " C -> Mode: " + mode);

        System.out.println("Recommended Target Temperature: " + targetTemp + " C");


    }
}