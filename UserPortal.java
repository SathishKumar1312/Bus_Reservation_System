package Bus_Reservation;

import java.io.*;
import java.util.Scanner;

public class UserPortal {
    static Scanner sc = new Scanner(System.in);
    static String name;
    static String path = "E://Java_Programming//Bus_Reservation//Files//";

    public static void login() {
        System.out.print("\nEnter your name : ");
        name = sc.nextLine();
        System.out.print("Enter password : ");
        String pwd = sc.nextLine();

        boolean userExists = false;
        boolean passwordCorrect = false;

        try (BufferedReader br = new BufferedReader(
                new FileReader(path + "Users.txt"))) {
            while (br.readLine() != null) {
                String nameLine = br.readLine();
                if (nameLine != null && nameLine.length() > 7) {
                    String nameInFile = nameLine.substring(7).trim();
                    String pwdLine = br.readLine();
                    String pwdInFile = "";
                    if (pwdLine != null && pwdLine.length() > 10) {
                        pwdInFile = pwdLine.substring(10).trim();
                    }
                    if (name.equals(nameInFile) && pwd.equals(pwdInFile)) {
                        System.out.println("\nLogin Succesful !");
                        try {
                            display();
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } else if (name.equals(nameInFile)) {
                        userExists = true;
                    } else if (pwd.equals(pwdInFile)) {
                        passwordCorrect = true;
                    }
                }
                br.readLine(); // for "---------------"
            }
            if (!userExists) {
                System.out.println("No account Exist with this name!");
                System.out.print("Signup? Enter y/Y: ");
                char signup = sc.next().charAt(0);
                sc.nextLine(); // Clear buffer before calling signup
                if (signup == 'y' || signup == 'Y') {
                    signup();
                    return;
                }
            } else if (!passwordCorrect) {
                System.out.println("Invalid Credentials");
                System.out.print("Forget Password? Enter y/Y: ");
                sc.nextLine(); // Clear buffer before reading char
                char fpass = sc.nextLine().charAt(0);
                if (fpass == 'y' || fpass == 'Y') {
                    forgotPassword();
                    return;
                }
            }
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void signup() {
        System.out.print("\nEnter your name : ");
        String name = sc.nextLine();
        System.out.print("Enter password : ");
        String pwd = sc.nextLine();

        File f = new File(path + "Users.txt");
        try {
            f.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (BufferedReader br = new BufferedReader(
                new FileReader(path + "Users.txt"))) {
            while (br.readLine() != null) {
                String nameLine = br.readLine();
                if (nameLine != null && nameLine.length() > 7) {
                    String nameInFile = nameLine.substring(7).trim();
                    if (name.equals(nameInFile)) {
                        System.out.println("Account already Exists !");
                        return;
                    }
                    for (int i = 0; i < 2; i++) {
                        br.readLine();
                    }
                }
            }
        } catch (IOException e1) {
            e1.printStackTrace();
        }

        int id = (int) (Math.random() * 900000) + 100000;
        System.out.println("Your Generated ID is : " + id);

        try {
            FileWriter fw = new FileWriter(path + "Users.txt", true);
            fw.write("ID : " + id + "\n");
            fw.write("Name : " + name + "\n");
            fw.write("Password : " + pwd + "\n");
            fw.write("-------------------------------------" + "\n");
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("User added");
        return;
    }

    public static void forgotPassword() {
        try (BufferedReader br = new BufferedReader(
                new FileReader(path + "Users.txt"))) {
            boolean flag = false;
            while (br.readLine() != null) {
                String nameLine = br.readLine();
                if (nameLine != null && nameLine.length() > 7) {
                    String nameInFile = nameLine.substring(7).trim();
                    String pwdInFile = br.readLine().substring(10).trim();
                    if (name.equals(nameInFile)) {
                        System.out.println("\nYour Password is : " + pwdInFile);
                        return;
                    } else {
                        flag = true;
                    }
                }
                br.readLine(); // skip separator
            }
            if (flag) {
                System.out.println("\nNo account Exist with this name!");
            }
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void display() throws Exception {
        boolean flag = true;

        while (flag) {
            System.out.println("\nPlease select an option from the menu below:");
            System.out.println("1. View your Ticket");
            System.out.println("2. Book a Ticket");
            System.out.println("3. Cancel a Ticket");
            System.out.println("4. View Available Buses");
            System.out.println("5. Search for Buses");
            System.out.println("6. View Bus Schedule");
            System.out.println("0. Logout");
            System.out.print("Enter your choice : ");
            int choice = Integer.parseInt(sc.nextLine()); // safer than sc.nextInt()

            switch (choice) {
                case 1 -> TicketBooking.viewTicket();
                case 2 -> TicketBooking.bookTicket();
                case 3 -> TicketBooking.cancelTicket();
                case 4 -> AdminPortal.viewBuses();
                case 5 -> TicketBooking.searchForBuses();
                case 6 -> TicketBooking.viewBusSchedule();
                case 123 -> AdminPortal.adminLogin();
                case 0 -> {
                    System.out.println("\nThank You for Using the Application, " + name.toUpperCase() + "!");
                    flag = false;
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}