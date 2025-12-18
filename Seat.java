public class Seat {
    private final String seatId;
    private  boolean isBooked;
    public Seat(String seatId){
        this.seatId=seatId;
    }
    public boolean isBooked(){
        return isBooked;
    }
    public void setBooked(){
        isBooked=true;
    }

    public String getSeatId() {
        return seatId;
    }

    public void free(){
        isBooked=false;
    }
}
