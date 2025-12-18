import java.util.List;

public class BookingService {

    public synchronized boolean bookSeats(Show show, List<Seat> seats) {
        for (Seat seat : seats) {
            if (seat.isBooked()) {
                return false; // partial booking not allowed
            }
        }

        seats.forEach(Seat::book);
        return true;
    }

    public synchronized void cancelSeats(List<Seat> seats) {
        seats.forEach(Seat::free);
    }
}
