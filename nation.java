import java.util.Scanner;

public class nation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your gender (male/female): ");
        String gender = sc.nextLine();

        System.out.print("Enter your birth year : ");
        int birthYear = sc.nextInt();

        int currentYear = 2026;
        int age = currentYear - birthYear;

        if (age >= 18) {
            if (gender.equalsIgnoreCase("male")) {
                System.out.println("You can vote and serve nation");
            } else {
                System.out.println("You can vote");
            }
        } else {
            System.out.println("You can not vote");
        }

        sc.close();
    }
}