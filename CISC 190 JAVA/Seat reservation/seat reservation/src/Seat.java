public class Seat {                             //each seat starts as an object
    private String seatNumber;
    private String category;
    private double price;
    private boolean reserved;
    private String customerName;

    // new seats start out available
    public Seat(String seatNumber, String category, double price) {
        this.seatNumber = seatNumber;
        this.category = category;
        this.price = price;
        this.reserved = false;
        this.customerName = "";
    }

    // returns false if the seat is taken or the name is blank
    public boolean reserve(String name) {
        if (reserved || name == null || name.trim().isEmpty()) {
            return false;
        }
        customerName = name.trim();
        reserved = true;
        return true;
    }

    // returns false if there is nothing to cancel
    public boolean cancel() {
        if (!reserved) {
            return false;
        }
        customerName = "";
        reserved = false;
        return true;
    }

    public String getSeatNumber() { return seatNumber; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public boolean isReserved() { return reserved; }
    public String getCustomerName() { return customerName; }
}