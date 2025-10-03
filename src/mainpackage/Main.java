package mainpackage;

import train.Train;

public class Main {
    public static void main(String[] args) {
        Train[] trains = createTrains();

        String destination = "Київ";
        int hour = 10;

        System.out.println("Список поїздів до пункту призначення " + destination + ":");
        printByDestination(trains, destination);

        System.out.println("\nСписок поїздів до " + destination + " після " + hour + " години:");
        printByDestinationAndHour(trains, destination, hour);

        System.out.println("\nСписок поїздів до " + destination + " із загальними місцями:");
        printByDestinationWithGeneralSeats(trains, destination);
    }

    public static Train[] createTrains() {
        return new Train[] {
            new Train("Київ", 101, 9, 50, 30, 40, 10),
            new Train("Львів", 102, 15, 20, 20, 30, 5),
            new Train("Одеса", 103, 18, 0, 25, 35, 5),
            new Train("Київ", 104, 20, 10, 20, 15, 0),
            new Train("Львів", 105, 12, 5, 15, 10, 2)
        };
    }

    public static void printByDestination(Train[] trains, String destination) {
        for (Train t : trains) {
            if (t.getDestination().equalsIgnoreCase(destination)) {
                System.out.println(t);
            }
        }
    }

    public static void printByDestinationAndHour(Train[] trains, String destination, int hour) {
        for (Train t : trains) {
            if (t.getDestination().equalsIgnoreCase(destination) && t.getHour() > hour) {
                System.out.println(t);
            }
        }
    }

    public static void printByDestinationWithGeneralSeats(Train[] trains, String destination) {
        for (Train t : trains) {
            if (t.getDestination().equalsIgnoreCase(destination) && t.getGeneralSeats() > 0) {
                System.out.println(t);
            }
        }
    }
}
