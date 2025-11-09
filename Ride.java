public class Ride {
    private int id;
    private int userId;
    private String pickup;
    private String dropoff;
    private double fare;
    private String status;

    public Ride(int id, int userId, String pickup, String dropoff, double fare, String status) {
        this.id = id;
        this.userId = userId;
        this.pickup = pickup;
        this.dropoff = dropoff;
        this.fare = fare;
        this.status = status;
    }

    public Ride(int userId, String pickup, String dropoff, double fare, String status) {
        this.userId = userId;
        this.pickup = pickup;
        this.dropoff = dropoff;
        this.fare = fare;
        this.status = status;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getPickup() { return pickup; }
    public String getDropoff() { return dropoff; }
    public double getFare() { return fare; }
    public String getStatus() { return status; }
}
