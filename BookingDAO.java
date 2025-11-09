import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public void bookRide(int userId, int driverId) {
        String insertBooking = "INSERT INTO bookings (user_id, driver_id) VALUES (?, ?)";
        String updateDriver = "UPDATE drivers SET isAvailable = false WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(insertBooking);
             PreparedStatement stmt2 = conn.prepareStatement(updateDriver)) {

            stmt.setInt(1, userId);
            stmt.setInt(2, driverId);
            stmt.executeUpdate();

            stmt2.setInt(1, driverId);
            stmt2.executeUpdate();

            System.out.println(" Ride booked successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<String> getAllBookings() {
        List<String> bookings = new ArrayList<>();
        String sql = "SELECT b.id, u.name AS userName, d.name AS driverName, d.vehicle " +
                     "FROM bookings b " +
                     "JOIN users u ON b.user_id = u.id " +
                     "JOIN drivers d ON b.driver_id = d.id";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                bookings.add(rs.getInt("id") + " - " +
                             rs.getString("userName") + " -> " +
                             rs.getString("driverName") + " (" +
                             rs.getString("vehicle") + ")");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return bookings;
    }
}
