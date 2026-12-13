
package src;

import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmergencyService {

    ArrayList<Contact> contacts = new ArrayList<>();
    ArrayList<Alert> alertHistory = new ArrayList<>();

    public void registerContact(String name, String phone) {

        String sql = "INSERT INTO contacts (name, phone) VALUES (?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.executeUpdate();

            contacts.add(new Contact(name, phone));

            System.out.println("Contact registered successfully!");

        } catch (SQLException e) {
            System.out.println("Contact registration failed!");
            e.printStackTrace();
        }
    }

    public void createSOS(String message, Severity severity) {

        String sql = "INSERT INTO alerts (message, severity) VALUES (?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, message);
            ps.setString(2, severity.toString());
            ps.executeUpdate();

            Alert alert = new Alert(message, severity);
            alertHistory.add(alert);

            System.out.println("\nSOS ALERT CREATED");
            System.out.println("Severity: " + severity);

            sendNotification(alert);

        } catch (SQLException e) {
            System.out.println("SOS creation failed!");
            e.printStackTrace();
        }
    }

    public void sendNotification(Alert alert) {

        System.out.println("\nSimulated Notifications:");

        String sql = "SELECT name, phone FROM contacts";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                    "Notification sent to " +
                    rs.getString("name") + " (" +
                    rs.getString("phone") + ")"
                );
            }

            if (!found) {
                System.out.println("No emergency contacts registered.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void showAlertHistory() {

        System.out.println("\n--- ALERT HISTORY ---");

        String sql = "SELECT * FROM alerts ORDER BY id DESC";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("Message: " + rs.getString("message"));
                System.out.println("Severity: " + rs.getString("severity"));
                System.out.println("Time: " + rs.getTimestamp("alert_time"));
                System.out.println("-------------------");
            }

            if (!found) {
                System.out.println("No alerts found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void showContacts() {

        System.out.println("\n--- EMERGENCY CONTACTS ---");

        String sql = "SELECT * FROM contacts";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("-------------------");
            }

            if (!found) {
                System.out.println("No contacts registered.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
