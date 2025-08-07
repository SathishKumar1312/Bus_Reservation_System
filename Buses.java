package Bus_Reservation;

import java.io.Serializable;

public class Buses implements Comparable<Buses>, Serializable {
    private String busNumber;
    private String busName;
    private String busType;
    private String source;
    private String destination;
    private String departureTime;
    private String arrivalTime;
    private int totalSeats;
    private int availableSeats;
    private double fare;
    private static int busCount = 0;

    public Buses(String busNumber, String busName, String busType, String source, String destination,
            String departureTime, String arrivalTime, int totalSeats, int availableSeats, double fare) {
        this.busNumber = busNumber;
        this.busName = busName;
        this.busType = busType;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.fare = fare;
    }

    public String getBusNumber() {
        return busNumber;
    }

    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }

    public String getBusName() {
        return busName;
    }

    public void setBusName(String busName) {
        this.busName = busName;
    }

    public String getBusType() {
        return busType;
    }

    public void setBusType(String busType) {
        this.busType = busType;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    public static int getBusCount() {
        return busCount;
    }

    public static void setBusCount(int busCount) {
        Buses.busCount = busCount;
    }

    @Override
    public String toString() {
        return "Buses [busNumber=" + busNumber + ", busName=" + busName + ", busType=" + busType + ", source=" + source
                + ", destination=" + destination + ", departureTime=" + departureTime + ", arrivalTime=" + arrivalTime
                + ", totalSeats=" + totalSeats + ", availableSeats=" + availableSeats + ", fare=" + fare + "]";
    }

    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((busNumber == null) ? 0 : busNumber.hashCode());
        return result;
    }

    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Buses other = (Buses) obj;
        if (busNumber == null) {
            if (other.busNumber != null)
                return false;
        } else if (!busNumber.equals(other.busNumber))
            return false;
        return true;
    }

    @Override
    public int compareTo(Buses o) {
        Double fare1 = this.fare;
        Double fare2 = o.fare;
        return fare1.compareTo(fare2);
    }
}
