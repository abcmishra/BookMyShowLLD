import java.util.ArrayList;
import java.util.List;

public class ShowPublisher {
    private  final List<ShowObserver>observers = new ArrayList<>();
    public void registerObserver(ShowObserver showObserver){
        observers.add(showObserver);
    }
    public void notifyObservers(Show show){
        for(ShowObserver showObserver:observers){
            showObserver.onNewShowAdded(show);
        }
    }
}
