package Bus_Reservation;

public class LoadBusData {
    public static void main(String[] args) throws Exception {
        AdminPortal.createBus("BUS101", "CityXpress", "AC", "Chennai", "Salem",
                "06:30", "10:45", 40, 40, 500.0);
        AdminPortal.createBus("BUS102", "SpeedLine", "Non-AC", "Madurai",
                "Coimbatore", "08:00", "12:15", 45, 45, 400.0);
        AdminPortal.createBus("BUS103", "ComfortRide", "Sleeper", "Trichy",
                "Bangalore", "21:30", "05:30", 30, 30, 700.0);
        AdminPortal.createBus("BUS104", "MetroConnect", "AC", "Chennai",
                "Tirunelveli", "05:15", "11:45", 50, 50, 550.0);
        AdminPortal.createBus("BUS105", "GreenGo", "Non-AC", "Erode", "Vellore",
                "10:00", "14:30", 42, 42, 420.0);
        AdminPortal.createBus("BUS106", "SouthStar", "Sleeper", "Salem",
                "Kanyakumari", "19:45", "04:30", 35, 35, 800.0);
        AdminPortal.createBus("BUS107", "SkyLine", "AC", "Chennai", "Pondicherry", "07:00", "09:30", 40, 40, 300.0);
        AdminPortal.createBus("BUS108", "RapidGo", "Non-AC", "Madurai", "Tiruchendur", "06:45", "10:15", 45, 45, 350.0);
        AdminPortal.createBus("BUS109", "NightCruise", "Sleeper", "Trichy", "Hyderabad", "20:00", "06:00", 32, 32,
                950.0);
        AdminPortal.createBus("BUS110", "SilverLine", "AC", "Coimbatore", "Mysore", "05:30", "11:00", 38, 38, 480.0);
        AdminPortal.createBus("BUS111", "EcoRide", "Non-AC", "Vellore", "Chennai", "09:00", "11:30", 50, 50, 250.0);
        AdminPortal.createBus("BUS112", "StarSleeper", "Sleeper", "Tirunelveli", "Bangalore", "21:15", "06:45", 36, 36,
                820.0);
    }
}
