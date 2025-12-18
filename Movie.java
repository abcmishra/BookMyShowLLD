public class Movie {
    private  final String movieId;
    private final String name;
    private  final int durationInMinutes;

    public Movie(String movieId, String name, int durationInMinutes){
        this.movieId=movieId;
        this.name=name;
        this.durationInMinutes=durationInMinutes;
    }
    public String getName(){
        return name;
    }

    public String getMovieId() {
        return movieId;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }
}
