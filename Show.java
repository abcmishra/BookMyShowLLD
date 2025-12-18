import java.time.LocalDateTime;
import java.util.List;

public class Show {
    private final String showId;
    private final Movie movie;
    private final CinemaHall cinemaHall;
    private final LocalDateTime startTime;
    private final List<Seat>seatList;

    public Show(String showId,Movie movie,CinemaHall cinemaHall,LocalDateTime startTime,List<Seat>seatList){
     this.showId=showId;
     this.movie=movie;
     this.cinemaHall=cinemaHall;
     this.startTime=startTime;
     this.seatList=seatList;
    }

    public String getShowId() {
        return showId;
    }

    public CinemaHall getCinemaHall() {
        return cinemaHall;
    }

    public List<Seat> getSeatList() {
        return seatList;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public Movie getMovie() {
        return movie;
    }
}
