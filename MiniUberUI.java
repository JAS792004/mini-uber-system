import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class MiniUberUI extends JFrame {

    private UserDAO userDAO = new UserDAO();
    private RideDAO rideDAO = new RideDAO();
    private BookingDAO bookingDAO = new BookingDAO();

    private JTextArea outputArea;
    private JTable driverTable;
    private JTable bookingTable;

    public MiniUberUI() {
        setTitle("Mini Uber System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Top label
        JLabel header = new JLabel("Mini Uber Management System", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(header, BorderLayout.NORTH);

        // Left panel for actions
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(5, 1, 10, 10));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JButton addUserBtn = new JButton("Add User");
        JButton addDriverBtn = new JButton("Add Driver");
        JButton showDriversBtn = new JButton("Show All Drivers");
        JButton bookRideBtn = new JButton("Book a Ride");
        JButton showBookingsBtn = new JButton("Show All Bookings");

        Font btnFont = new Font("Arial", Font.BOLD, 14);
        for (JButton btn : new JButton[]{addUserBtn, addDriverBtn, showDriversBtn, bookRideBtn, showBookingsBtn}) {
            btn.setFont(btnFont);
            btn.setBackground(new Color(135, 206, 250));
            btn.setFocusPainted(false);
            leftPanel.add(btn);
        }

        add(leftPanel, BorderLayout.WEST);

        // Center panel for tables/output
        JTabbedPane tabbedPane = new JTabbedPane();

        // Driver table
        driverTable = new JTable();
        JScrollPane driverScroll = new JScrollPane(driverTable);
        tabbedPane.add("Drivers", driverScroll);

        // Booking table
        bookingTable = new JTable();
        JScrollPane bookingScroll = new JScrollPane(bookingTable);
        tabbedPane.add("Bookings", bookingScroll);

        add(tabbedPane, BorderLayout.CENTER);

        // Button actions
        addUserBtn.addActionListener(e -> addUser());
        addDriverBtn.addActionListener(e -> addDriver());
        showDriversBtn.addActionListener(e -> showDrivers());
        bookRideBtn.addActionListener(e -> bookRide());
        showBookingsBtn.addActionListener(e -> showBookings());
    }

    private void addUser() {
        String name = JOptionPane.showInputDialog(this, "Enter name:");
        String email = JOptionPane.showInputDialog(this, "Enter email:");
        String password = JOptionPane.showInputDialog(this, "Enter password:");
        userDAO.addUser(new User(name, email, password));
        JOptionPane.showMessageDialog(this, "✅ User added: " + name);
    }

    private void addDriver() {
        String name = JOptionPane.showInputDialog(this, "Enter driver name:");
        String vehicle = JOptionPane.showInputDialog(this, "Enter vehicle:");
        rideDAO.addDriver(new Driver(name, vehicle, true));
        JOptionPane.showMessageDialog(this, "✅ Driver added: " + name);
    }

    private void showDrivers() {
        List<Driver> drivers = rideDAO.getAllDrivers();
        String[] columns = {"ID", "Name", "Vehicle", "Available"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        for (Driver d : drivers) {
            model.addRow(new Object[]{d.getId(), d.getName(), d.getVehicle(), d.isAvailable()});
        }
        driverTable.setModel(model);
    }

    private void bookRide() {
        // Dropdowns for user and driver selection
        List<User> users = userDAO.getAllUsers();
        List<Driver> drivers = rideDAO.getAllDrivers();

        String[] userOptions = users.stream().map(u -> u.getId() + " - " + u.getName()).toArray(String[]::new);
        String[] driverOptions = drivers.stream().filter(Driver::isAvailable).map(d -> d.getId() + " - " + d.getName()).toArray(String[]::new);

        if(userOptions.length == 0 || driverOptions.length == 0){
            JOptionPane.showMessageDialog(this, "No users or available drivers to book!");
            return;
        }

        String selectedUser = (String) JOptionPane.showInputDialog(this, "Select User:", "Book Ride", JOptionPane.PLAIN_MESSAGE, null, userOptions, userOptions[0]);
        String selectedDriver = (String) JOptionPane.showInputDialog(this, "Select Driver:", "Book Ride", JOptionPane.PLAIN_MESSAGE, null, driverOptions, driverOptions[0]);

        int userId = Integer.parseInt(selectedUser.split(" - ")[0]);
        int driverId = Integer.parseInt(selectedDriver.split(" - ")[0]);

        bookingDAO.bookRide(userId, driverId);
        JOptionPane.showMessageDialog(this, "🚗 Ride booked successfully!");
        showDrivers(); // update driver availability
        showBookings(); // refresh bookings
    }

    private void showBookings() {
        List<String> bookings = bookingDAO.getAllBookings();
        String[] columns = {"Booking"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        for(String b : bookings){
            model.addRow(new Object[]{b});
        }
        bookingTable.setModel(model);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MiniUberUI().setVisible(true);
        });
    }
}
