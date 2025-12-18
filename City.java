public class City {
    private final String cityId;
    private final String cityName;

    public City(String cityId,String cityName){
        this.cityId=cityId;
        this.cityName=cityName;
    }

    public String getCityName() {
        return cityName;
    }

    public String getCityId() {
        return cityId;
    }

}
