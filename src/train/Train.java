package train;

public class Train {
    private String destination;
    private int number;
    private int hour;
    private int generalSeats;
    private int coupeSeats;
    private int platzkartSeats;
    private int luxSeats;

    public Train(String destination, int number, int hour, int generalSeats, int coupeSeats, int platzkartSeats, int luxSeats) {
        this.destination = destination;
        this.number = number;
        this.hour = hour;
        this.generalSeats = generalSeats;
        this.coupeSeats = coupeSeats;
        this.platzkartSeats = platzkartSeats;
        this.luxSeats = luxSeats;
    }

    public String getDestination() { return destination; }
    public int getHour() { return hour; }
    public int getGeneralSeats() { return generalSeats; }

    @Override
    public String toString() {
        return "Поїзд №" + number + " до " + destination +
               ", відправка о " + hour + " годині, Місця: [Загальні: " + generalSeats +
               ", Купе: " + coupeSeats + ", Плацкарт: " + platzkartSeats + ", Люкс: " + luxSeats + "]";
    }
}
