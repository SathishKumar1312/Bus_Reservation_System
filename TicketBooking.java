package Bus_Reservation;

import java.io.*;
import java.util.*;

public class TicketBooking {
    static Scanner sc = new Scanner(System.in);
    static String path = "E://Java_Programming//Bus_Reservation//Files//";

    public static void bookTicket() throws Exception {
        List<Buses> buses = AdminPortal.getBusData();
        System.out.println("Available Buses : ");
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
        System.out.print("\nEnter the bus number to book ticket : ");
        String userBusNumber = sc.nextLine();

        Buses bus = findBus(userBusNumber);
        if (bus == null) {
            System.out.println("Invalid Bus Number");
            return;
        }

        System.out.println("Ticket price is : " + bus.getFare() + " per ticket");

        System.out.print("Enter the number of tickets : ");
        int ticketCount = sc.nextInt();

        if ((bus.getAvailableSeats() - ticketCount) < 0) {
            System.out.println("\nOnly available " + bus.getAvailableSeats() + " seats!");
            return;
        }

        double totalPrice = bus.getFare() * ticketCount;
        System.out.println("Total Price for " + ticketCount + " tickets is : " + totalPrice);
        System.out.print("Do you want to confirm booking? (yes/no): ");
        char confirm = sc.next().charAt(0);
        if (confirm != 'y' && confirm != 'Y') {
            System.out.println("\nBooking cancelled.");
            return;
        }

        String name = UserPortal.name;

        bus.setAvailableSeats(bus.getAvailableSeats() - ticketCount);
        buses.set(buses.indexOf(bus), bus);
        AdminPortal.modifiedBusData(buses);

        System.out.println("----------------------------------------");
        System.out.println("Your ticket Booked!");
        System.out.println("You have booked " + ticketCount + " tickets for bus " + bus.getBusNumber() + " - "
                + bus.getBusName());
        System.out.println("Total Price : " + totalPrice);
        System.out.println("From " + bus.getSource() + " to " + bus.getDestination());
        System.out.println("Starts at " + bus.getDepartureTime() + ", Reach at " + bus.getArrivalTime());
        System.out.println("----------------------------------------");

        FileWriter fw = new FileWriter(path + "Tickets.txt", true);
        fw.write("----------------------------------------\n");
        fw.append("Ticket Booker Name : " + name + "\n");
        fw.append("Number of Tickets : " + ticketCount + "\n");
        fw.append("Total Price : " + totalPrice + "\n");
        fw.append(bus.getBusNumber() + " - " + bus.getBusName() + "\n");
        fw.append("From " + bus.getSource() + " to " + bus.getDestination() + "\n");
        fw.append("Starts at " + bus.getDepartureTime() + ", Reach at " + bus.getArrivalTime() + "\n");
        fw.write("----------------------------------------\n");
        fw.close();
    }

    public static Buses findBus(String busDetail) throws Exception {
        List<Buses> buses = AdminPortal.getBusData();
        for (int i = 0; i < buses.size(); i++) {
            Buses bus = buses.get(i);
            if (bus.getBusNumber().equalsIgnoreCase(busDetail) || bus.getSource().equalsIgnoreCase(busDetail)) {
                return bus;
            }
        }
        return null;
    }

    public static void viewTicket() throws Exception {
        String name = UserPortal.name;
        String nameInFile = "";
        FileReader fr = new FileReader(path + "Tickets.txt");
        BufferedReader br = new BufferedReader(fr);
        String line = "";
        boolean flag = true;
        while ((line = br.readLine()) != null) {
            if (line.length() > 21) {
                nameInFile = line.substring(21).trim();
                if (name.equals(nameInFile)) {
                    System.out.println("\nYour ticket : ");
                    System.out.println("----------------------------------------");
                    for (int i = 0; i < 5; i++) {
                        System.out.println(br.readLine());
                    }
                    System.out.println("----------------------------------------");
                    flag = false;
                }
            }
        }
        if (flag) {
            System.out.println("\nNo tickets found for user: " + name);
        }
        br.close();
    }

    public static void cancelTicket() throws Exception {
        String name = UserPortal.name;
        String nameInFile = "";
        FileReader fr = new FileReader(path + "Tickets.txt");
        BufferedReader br = new BufferedReader(fr);
        String line = "";
        String text = "";
        String busNumber = "";
        int count = 0;
        double price = 0;
        boolean found = false;
        while ((line = br.readLine()) != null) {
            boolean flag = true;
            if (line.length() > 21) {
                nameInFile = line.substring(21).trim();
                if (name.equals(nameInFile)) {
                    flag = false;
                    found = true;
                    String ticketCountLine = br.readLine();
                    count = Integer.parseInt(ticketCountLine.substring(19).trim());
                    String priceLine = br.readLine().substring(14).trim();
                    price = Double.parseDouble(priceLine);
                    busNumber = br.readLine().substring(0, 7).trim();
                    for (int i = 0; i < 4; i++) {
                        br.readLine();
                    }
                }
            }
            if (flag) {
                text += line + "\n";
            }
        }
        if (!found) {
            System.out.println("\nNo tickets to Cancel for user: " + name);
        } else {
            Buses bus = findBus(busNumber);
            if (bus == null) {
                System.out.println("Invalid Bus Number");
                br.close();
                return;
            }
            System.out.println("\nYou will get a refund of only 70% of " + price + " for " + count
                    + " tickets, which is " + (price * 0.7) + ".");
            System.out.print("Do you want to confirm cancellation? (yes/no): ");
            char confirm = sc.next().charAt(0);
            if (confirm != 'y' && confirm != 'Y') {
                System.out.println("Ticket cancellation aborted.");
                br.close();
                return;
            }
            bus.setAvailableSeats(bus.getAvailableSeats() + count);
            List<Buses> buses = AdminPortal.getBusData();
            buses.set(buses.indexOf(bus), bus);
            AdminPortal.modifiedBusData(buses);
            br.close();

            FileWriter fw = new FileWriter(path + "Tickets.txt");
            fw.write(text);
            fw.close();
            System.out.println("\nTicket cancelled successfully!\n");
        }

    }

    public static void searchForBuses() throws Exception {
        System.out.print("Enter Source Place or Bus Number : ");
        String source = sc.nextLine();

        List<Buses> buses = AdminPortal.getBusData();
        boolean found = false;
        System.out.println();
        for (int i = 0; i < buses.size(); i++) {
            Buses bus = buses.get(i);
            if (bus.getSource().equalsIgnoreCase(source) || bus.getBusNumber().equalsIgnoreCase(source)) {
                System.out.printf("%-7s - %-30s - %-15s - Available Seats: %02d\n",
                        bus.getBusNumber(),
                        bus.getSource() + " to " + bus.getDestination(),
                        bus.getBusName(),
                        bus.getAvailableSeats());
                found = true;
            }
        }
        if (!found) {
            System.out.println("\nNo buses found for the given source or bus number.");
        }
    }

    public static void viewBusSchedule() throws Exception {
        AdminPortal.viewBuses();
        System.out.print("\nEnter Bus Number or Source place to view schedule : ");
        String busDetail = sc.nextLine();

        boolean flag = true;

        Buses bus = findBus(busDetail);
        if (bus != null) {
            flag = false;
            System.out.println("\nStarts at " + bus.getDepartureTime() + ", Reach at " + bus.getArrivalTime());
        } else {
            List<Buses> buses = AdminPortal.getBusData();
            for (int i = 0; i < buses.size(); i++) {
                Buses busSource = buses.get(i);
                if (busSource.getSource().equalsIgnoreCase(busDetail)) {
                    flag = false;
                    System.out.println(
                            "Starts at " + busSource.getDepartureTime() + ", Reach at " + busSource.getArrivalTime());
                }
            }
        }

        if (flag) {
            System.out.println("Invalid Input!");
        }

    }
}
