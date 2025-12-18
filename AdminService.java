public class AdminService {
    private final ShowPublisher showPublisher;

    public AdminService(ShowPublisher showPublisher) {
        this.showPublisher = showPublisher;
    }

    public void addShow(CinemaHall hall, Show show) {
        hall.addShow(show);
        showPublisher.notifyObservers(show);
    }
}
