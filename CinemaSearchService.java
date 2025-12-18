import java.util.*;

public class CinemaSearchService implements ShowObserver {

    // cityId -> movieId -> list of cinema halls
    private final Map<String, Map<String, Set<CinemaHall>>> index = new HashMap<>();

    @Override
    public void onNewShowAdded(Show show) {
        String cityId = show.getCinemaHall().getCity().getCityId();
        String movieId = show.getMovie().getMovieId();

        index
                .computeIfAbsent(cityId, c -> new HashMap<>())
                .computeIfAbsent(movieId, m -> new HashSet<>())
                .add(show.getCinemaHall());
    }

    public Set<CinemaHall> getCinemas(String cityId, String movieId) {
        return index
                .getOrDefault(cityId, Collections.emptyMap())
                .getOrDefault(movieId, Collections.emptySet());
    }
}
