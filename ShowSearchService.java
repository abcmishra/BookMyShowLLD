import java.util.*;

public class ShowSearchService implements ShowObserver {

    // hallId -> movieId -> list of shows
    private final Map<String, Map<String, List<Show>>> index = new HashMap<>();

    @Override
    public void onNewShowAdded(Show show) {
        String hallId = show.getCinemaHall().getHallId();
        String movieId = show.getMovie().getMovieId();

        index
                .computeIfAbsent(hallId, h -> new HashMap<>())
                .computeIfAbsent(movieId, m -> new ArrayList<>())
                .add(show);
    }

    public List<Show> getShows(String hallId, String movieId) {
        return index
                .getOrDefault(hallId, Collections.emptyMap())
                .getOrDefault(movieId, Collections.emptyList());
    }
}
