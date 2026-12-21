package Day3;

import java.util.Scanner;

class Checker {

    public void access() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the permission code: ");
        int number = sc.nextInt();

        calculate(number);
    }

    public void calculate(int num) {

        if (num < 0 || num > 7) {
            System.out.println("Invalid Permission Code");
            return;
        }
        String view = (num & 1) != 0 ? "Yes" : "No";
        String edit = (num & 2) != 0 ? "Yes" : "No";
        String delete = (num & 4) != 0 ? "Yes" : "No";

        System.out.println("Code " + num + " -> View: " + view + " | Edit: " + edit + " | Delete: " + delete);
    }
}

public class Combined_Access_Rights_Checker {

    public static void main(String[] args) {

        Checker obj = new Checker();
        obj.access();
    }
}