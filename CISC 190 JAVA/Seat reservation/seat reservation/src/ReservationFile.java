import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ReservationFile {
    private static final Path FILE = Paths.get("data", "reservations.txt");

    // returns the seat with this number, or null if there isn't one
    public static Seat findSeat(Seat[][] seats, String seatNumber) {
        for (Seat[] row : seats) {
            for (Seat seat : row) {
                if (seat.getSeatNumber().equalsIgnoreCase(seatNumber.trim())) {
                    return seat;
                }
            }
        }
        return null;
    }

    // loads reservations and returns how many bad lines were skipped
    public static int load(Seat[][] seats) throws IOException {
        if (Files.notExists(FILE)) {
            return 0; // first run, all seats stay available
        }

        int badLines = 0;
        for (String line : Files.readAllLines(FILE)) {
            String[] parts = line.split(",", 2); // split at first comma only
            if (parts.length < 2) {
                badLines++;
                continue;
            }
            Seat seat = findSeat(seats, parts[0]);
            if (seat == null || !seat.reserve(parts[1])) {
                badLines++;
            }
        }
        return badLines;
    }

    public static void save(Seat[][] seats) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Seat[] row : seats) {
            for (Seat seat : row) {
                if (seat.isReserved()) {
                    lines.add(seat.getSeatNumber() + "," + seat.getCustomerName());
                }
            }
        }
        Files.createDirectories(FILE.getParent());
        Files.write(FILE, lines);
    }
}