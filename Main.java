package Bus_Reservation;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to the Bus Reservation System!");

        boolean flag = true;
        while (flag) {
            System.out.println("\n1. Login");
            System.out.println("2. SignUp");
            System.out.println("3. Exit");
            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> UserPortal.login();
                case 2 -> UserPortal.signup();
                case 3 -> {
                    flag = false;
                    break;
                }
                default -> System.out.println("\nInvalid choice! Please try again.");
            }
        }

    }
}