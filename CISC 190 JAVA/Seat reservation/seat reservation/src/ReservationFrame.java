import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class ReservationFrame extends JFrame {
    private final Seat[][] seats = new Seat[5][6];
    private final JButton[][] buttons = new JButton[5][6];
    private boolean loadFailed = false;

    public ReservationFrame() {
        super("Seat Reservation System");
        createSeats();
        buildWindow();
        loadReservations();
        refreshSeats();
    }

    private void createSeats() {
        for (int r = 0; r < 5; r++) {
            String category = "Economy";
            double price = 12;
            if (r < 2) {
                category = "Premium";
                price = 25;
            } else if (r < 4) {
                category = "Standard";
                price = 18;
            }
            for (int c = 0; c < 6; c++) {
                String number = (r + 1) + "" + (char) ('A' + c);
                seats[r][c] = new Seat(number, category, price);
            }
        }
    }

    private void buildWindow() {
        add(new JLabel("SCREEN", SwingConstants.CENTER), BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(5, 6, 5, 5));
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 6; c++) {
                Seat seat = seats[r][c];
                JButton button = new JButton(seat.getSeatNumber());
                button.addActionListener(e -> showMessage(describe(seat)));
                buttons[r][c] = button;
                grid.add(button);
            }
        }
        add(grid, BorderLayout.CENTER);
            //pressing triggers action listener
        JPanel controls = new JPanel();
        addControl(controls, "Reserve", this::reserveSeat);
        addControl(controls, "Cancel", this::cancelSeat);
        addControl(controls, "Search", this::searchReservation);
        addControl(controls, "Summary", this::showSummary);
        add(controls, BorderLayout.SOUTH);

        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void addControl(JPanel panel, String text, Runnable action) {
        JButton button = new JButton(text);
        button.addActionListener(e -> action.run());
        panel.add(button);
    }

    private void reserveSeat() {
        String number = JOptionPane.showInputDialog(this, "Seat number:");
        if (number == null) return;
        Seat seat = ReservationFile.findSeat(seats, number);
        if (seat == null) {
            showMessage("That seat does not exist.");
            return;
        }
        if (seat.isReserved()) {
            showMessage("That seat is already reserved.");
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Customer name:");
        if (name == null) return;
        if (!seat.reserve(name)) {                   //reserve or return name cannot be empty
            showMessage("The name cannot be empty.");
            return;
        }
        saveReservations();
        refreshSeats();
        showMessage(describe(seat));
    }

    private void cancelSeat() {
        String number = JOptionPane.showInputDialog(this, "Seat number:");
        if (number == null) return;
        Seat seat = ReservationFile.findSeat(seats, number);
        if (seat == null) {
            showMessage("That seat does not exist.");
        } else if (!seat.cancel()) {
            showMessage("That seat is not reserved.");
        } else {
            saveReservations();
            refreshSeats();
            showMessage("Reservation canceled.");
        }
    }

    private void searchReservation() {
        String text = JOptionPane.showInputDialog(this, "Seat number or name:");
        if (text == null || text.trim().isEmpty()) return;
        text = text.trim();
        String results = "";
        for (Seat[] row : seats) {
            for (Seat seat : row) {
                if (seat.getSeatNumber().equalsIgnoreCase(text)
                        || seat.getCustomerName().equalsIgnoreCase(text)) {
                    results += describe(seat) + "\n\n";
                }
            }
        }
        showMessage(results.isEmpty() ? "No match was found." : results);
    }

    private void showSummary() {
        int total = 0, reserved = 0, premium = 0, standard = 0, economy = 0;
        double revenue = 0;
        for (Seat[] row : seats) {
            for (Seat seat : row) {
                total++;
                if (!seat.isReserved()) continue;
                reserved++;
                revenue += seat.getPrice();
                if (seat.getCategory().equals("Premium")) premium++;
                else if (seat.getCategory().equals("Standard")) standard++;
                else economy++;
            }
        }
        showMessage("Total seats: " + total
                + "\nReserved: " + reserved
                + "\nAvailable: " + (total - reserved)
                + "\nRevenue: $" + String.format("%.2f", revenue)
                + "\nPremium: " + premium
                + "\nStandard: " + standard
                + "\nEconomy: " + economy);
    }

    private String describe(Seat seat) {
        return "Seat: " + seat.getSeatNumber()
                + "\nCustomer: " + (seat.isReserved() ? seat.getCustomerName() : "none")
                + "\nCategory: " + seat.getCategory()
                + "\nPrice: $" + String.format("%.2f", seat.getPrice())
                + "\nStatus: " + (seat.isReserved() ? "Reserved" : "Available");
    }

    private void refreshSeats() {
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 6; c++) {
                buttons[r][c].setBackground(seats[r][c].isReserved() ? Color.RED : Color.GREEN);
            }
        }
    }

    private void loadReservations() {
        try {
            int badLines = ReservationFile.load(seats);
            if (badLines > 0) {
                showMessage("Skipped " + badLines + " bad line(s) in the file.");
            }
        } catch (IOException e) {
            loadFailed = true;
            showMessage("Could not read the reservation file.");
        }
    }

    private void saveReservations() {
        if (loadFailed) { // don't overwrite a file we couldn't read
            showMessage("Not saved: the file could not be read at startup.");
            return;
        }
        try {
            ReservationFile.save(seats);
        } catch (IOException e) {
            showMessage("Could not save. This change will be lost on exit.");
        }
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}