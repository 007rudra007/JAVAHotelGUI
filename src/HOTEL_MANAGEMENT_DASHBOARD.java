import javax.swing.*;
import java.awt.*;

public class HOTEL_MANAGEMENT_DASHBOARD extends JFrame {

    public HOTEL_MANAGEMENT_DASHBOARD() {
        setTitle("Hotel Dashboard");
        setSize(1020, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel header = new JLabel("  Hotel Management System");
        header.setBounds(10, 10, 980, 45);
        header.setOpaque(true);
        header.setBackground(Color.BLUE);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        add(header);

        JPanel sidebar = new JPanel();
        sidebar.setBounds(10, 65, 200, 430);
        sidebar.setBackground(Color.WHITE);
        sidebar.setLayout(new GridLayout(7, 1, 5, 10));
        add(sidebar);

        JButton dashboard = new JButton("Dashboard");
        JButton rooms = new JButton("Rooms");
        JButton guests = new JButton("Guests");
        JButton bookings = new JButton("Bookings");
        JButton schedule = new JButton("Stay Schedule");
        JButton invoices = new JButton("Invoices");
        JButton logout = new JButton("Logout");

        sidebar.add(dashboard);
        sidebar.add(rooms);
        sidebar.add(guests);
        sidebar.add(bookings);
        sidebar.add(schedule);
        sidebar.add(invoices);
        sidebar.add(logout);

        JLabel banner = new JLabel(
                "<html><center>Hospitality Made Effortless<br>"
                        + "<small>Seamless room allocation, guest check-ins, "
                        + "and folio billing</small></center></html>",
                JLabel.CENTER
        );
        banner.setBounds(225, 65, 765, 120);
        banner.setOpaque(true);
        banner.setBackground(Color.LIGHT_GRAY);
        banner.setFont(new Font("Arial", Font.BOLD, 25));
        add(banner);

        addCard("Total Rooms", "64", new Color(190, 220, 255), 225);
        addCard("Available", "21", new Color(185, 245, 205), 422);
        addCard("Occupied", "43", new Color(255, 220, 180), 619);
        addCard("Check-Outs", "14", new Color(230, 210, 250), 816);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addCard(String title, String value, Color color, int x) {
        JPanel card = new JPanel(new GridLayout(2, 1));
        card.setBounds(x, 200, 174, 110);
        card.setBackground(color);

        JLabel heading = new JLabel(title, JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 15));

        JLabel number = new JLabel(value, JLabel.CENTER);
        number.setFont(new Font("Arial", Font.BOLD, 35));

        card.add(heading);
        card.add(number);
        add(card);
    }

    public static void main(String[] cp) {
        new HOTEL_MANAGEMENT_DASHBOARD();
    }
}
