package Day3;

import java.util.Scanner;

class Water_Supply {

    public void billShops() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Usage: ");
        int usage = sc.nextInt();

        calculate(usage);

        sc.close();
    }

    public void calculate(int usage) {

        double usageCharge = 0;
        double rebate = 0;
        double levy = 0;
        double total;

        if (usage < 0) {
            System.out.println("Invalid Water Usage");
            return;
        }

        // Progressive Slab Calculation
        if (usage <= 20) {
            usageCharge = usage * 15;
        }
        else if (usage <= 50) {
            usageCharge = (20 * 15) + ((usage - 20) * 28);
        }
        else {
            usageCharge = (20 * 15) + (30 * 28) + ((usage - 50) * 42);
        }

        // Rebate and Levy Calculation
        if (usage < 15) {
            rebate = 100;
        }
        else if (usage > 60) {
            levy = usageCharge * 0.12;
        }

        total = usageCharge + levy - rebate;

        System.out.printf("Usage Charge: Rs %.2f", usageCharge);

        if (usage < 15) {
            System.out.printf(" | Rebate: Rs %.2f", rebate);
        }
        else if (usage > 60) {
            System.out.printf(" | Levy (12%%): Rs %.2f", levy);
        }

        System.out.printf(" | Total: Rs %.2f%n", total);
    }
}

public class Water_Supply_Meter_Tiered_Commercial_Bill {

    public static void main(String[] args) {

        Water_Supply anjha = new Water_Supply();
        anjha.billShops();
    }
}