package Day3;

import java.util.Scanner;

class Student {

    public void Division() {

        int arr[] = new int[3];
        int sum = 0;

        Scanner sc = new Scanner(System.in);

        System.out.print("Marks: ");

        for (int i = 0; i < 3; i++) {

            arr[i] = sc.nextInt();
            if (arr[i] < 0 || arr[i] > 100) {
                System.out.println("Invalid Marks");
                return;
            }

            sum += arr[i];
        }

        double percentage = sum / 3.0;
        double score = percentage / 10.0;

        String standing;

        if (arr[0] < 40 || arr[1] < 40 || arr[2] < 40) {
            standing = "Fail";
        }
        else if (score >= 8.5 && arr[0] >= 50
                && arr[1] >= 50 && arr[2] >= 50) {

            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else if (score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }

        System.out.printf(
            "Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
            percentage, score, standing
        );

        
    }
}

public class University_Ending_Score_Honors_Standing_Converter {

    public static void main(String[] args) {

        Student anjha = new Student();
        anjha.Division();
    }
}