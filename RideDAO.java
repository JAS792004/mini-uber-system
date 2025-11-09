import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RideDAO {

    public void addDriver(Driver driver) {
        String sql = "INSERT INTO drivers (name, vehicle, isAvailable) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, driver.getName());
            stmt.setString(2, driver.getVehicle());
            stmt.setBoolean(3, driver.isAvailable());
            stmt.executeUpdate();

            System.out.println(" Driver added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Driver> getAllDrivers() {
        List<Driver> drivers = new ArrayList<>();
        String sql = "SELECT * FROM drivers";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                drivers.add(new Driver(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("vehicle"),
                        rs.getBoolean("isAvailable")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return drivers;
    }
}
