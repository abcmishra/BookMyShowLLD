import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CinemaHall {
    private final String hallId;
    private final String name;
    private final City city;
    private final List<Show> showList = new ArrayList<>();

    public CinemaHall(String hallId,String name,City city){
        this.hallId=hallId;
        this.name=name;
        this.city=city;

    }

    public void addShow(Show show){
        showList.add(show);
    }
    public List<Show> getShowList(){
        return Collections.unmodifiableList(showList);
    }

    public String getName() {
        return name;
    }

    public String getHallId() {
        return hallId;
    }

    public City getCity() {
        return city;
    }
}
