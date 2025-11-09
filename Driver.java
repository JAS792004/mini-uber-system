public class Driver {
    private int id;
    private String name;
    private String vehicle;
    private boolean isAvailable;

    public Driver(int id, String name, String vehicle, boolean isAvailable) {
        this.id = id;
        this.name = name;
        this.vehicle = vehicle;
        this.isAvailable = isAvailable;
    }

    public Driver(String name, String vehicle, boolean isAvailable) {
        this.name = name;
        this.vehicle = vehicle;
        this.isAvailable = isAvailable;
    }

    // Getters and setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getVehicle() { return vehicle; }
    public boolean isAvailable() { return isAvailable; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setVehicle(String vehicle) { this.vehicle = vehicle; }
    public void setAvailable(boolean available) { isAvailable = available; }
}
