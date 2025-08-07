package Bus_Reservation;

import java.io.*;
import java.util.*;

public class AdminPortal {
    static Scanner sc = new Scanner(System.in);
    static List<Buses> buses = new ArrayList<>();

    static String path = "E://Java_Programming//Bus_Reservation//Files//";

    public static boolean adminLogin() throws Exception {
        System.out.println("Welcome to the Admin Portal!");
        System.out.println("Please enter your admin credentials to proceed.");
        System.out.print("Enter username : ");
        String name = sc.nextLine();
        System.out.print("Enter Password : ");
        String pwd = sc.nextLine();

        buses = getBusData();
        buses.sort((a, b) -> Double.compare(b.getFare(), a.getFare()));
        System.out.println(buses);
        if (name.equalsIgnoreCase("sk") && pwd.equals("123")) {
            System.out.println("Admin login successful. You can now manage the bus reservation system.");
            System.out.println("Total Buses Available : " + buses.size());
            System.out.println("Do you want to add a new bus? (yes/no)");
            char choice = sc.nextLine().charAt(0);
            if (choice == 'y' || choice == 'Y') {
                promptAndCreateBus();
            } else {
                System.out.println("Returning to main menu.");
            }
            return true;
        } else {
            System.out.println("Invalid Credentials!");
            System.out.println("Please try again!");
            return false;
        }
    }

    public static boolean createBus(String busNumber, String busName, String busType, String source, String destination,
            String departureTime, String arrivalTime, int totalSeats, int availableSeats, double fare)
            throws Exception {
        Buses bus = new Buses(busNumber, busName, busType, source, destination, departureTime, arrivalTime, totalSeats,
                availableSeats, fare);
        if (buses.add(bus)) {
            makeSerializedFile(buses);
            return true;
        }
        return false;
    }

    public static void modifiedBusData(List<Buses> buses) throws Exception {
        makeSerializedFile(buses);
    }

    public static void promptAndCreateBus() {
        System.out.println("\nCreate a new bus:");
        System.out.println("Please enter the bus details as prompted.");
        try {
            System.out.print("Enter Bus Number: ");
            String busNumber = sc.nextLine().trim();

            System.out.print("Enter Bus Name: ");
            String busName = sc.nextLine().trim();

            System.out.print("Enter Bus Type (AC / Non-AC / Sleeper): ");
            String busType = sc.nextLine().trim();

            System.out.print("Enter Source: ");
            String source = sc.nextLine().trim();

            System.out.print("Enter Destination: ");
            String destination = sc.nextLine().trim();

            System.out.print("Enter Departure Time (HH:mm): ");
            String departureTime = sc.nextLine().trim();

            System.out.print("Enter Arrival Time (HH:mm): ");
            String arrivalTime = sc.nextLine().trim();

            System.out.print("Enter Total Seats: ");
            int totalSeats = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter Available Seats: ");
            int availableSeats = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter Fare: ");
            double fare = Double.parseDouble(sc.nextLine().trim());

            boolean success = AdminPortal.createBus(busNumber, busName, busType, source, destination,
                    departureTime, arrivalTime, totalSeats, availableSeats, fare);

            if (success) {
                System.out.println("✅ Bus created successfully!");
            } else {
                System.out.println("⚠️ Failed to create bus. It may already exist.");
            }

        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid number format. Please enter valid integers and decimals.");
        } catch (Exception e) {
            System.out.println("❌ Error occurred while creating bus: " + e.getMessage());
        }
    }

    public static void viewBuses() throws Exception {
        List<Buses> buses = AdminPortal.getBusData();
        if (buses.isEmpty()) {
            System.out.println("\nNo buses available.");
            return;
        }
        System.out.println("\nAvailable Buses:");
        for (int i = 0; i < buses.size(); i++) {
            Buses bus = buses.get(i);
            if (bus.getAvailableSeats() > 0) {
                System.out.printf("%-7s - %-30s - %-15s - Available Seats: %02d\n",
                        bus.getBusNumber(),
                        bus.getSource() + " to " + bus.getDestination(),
                        bus.getBusName(),
                        bus.getAvailableSeats());
            }
        }
    }

    public static void makeSerializedFile(List<Buses> bus) throws Exception {
        FileOutputStream fos = new FileOutputStream(path + "Buses.ser");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(bus);
        oos.close();
        fos.close();
        System.out.println("Serialized data is saved in Buses.ser");
    }

    @SuppressWarnings("unchecked")
    public static List<Buses> getBusData() throws Exception {
        buses.clear();
        FileInputStream fis = new FileInputStream(path + "Buses.ser");
        ObjectInputStream ois = new ObjectInputStream(fis);
        Object buses = ois.readObject();
        ois.close();
        fis.close();
        return (List<Buses>) buses;
    }

}
