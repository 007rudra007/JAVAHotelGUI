import javax.swing.*;
import java.awt.*;

public class RoomEntry extends JFrame {
    JTextField roomNo, tariff, amenities;
    JComboBox<String> roomType, floor, capacity;

    public RoomEntry() {
        setTitle("Room Entry");
        setSize(650, 420);
        setLocationRelativeTo(null); // Centers the window on screen
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        // HEADER
        JLabel header = new JLabel("   Room Entry Form");
        header.setBounds(10, 10, 615, 35);
        header.setOpaque(true);
        header.setBackground(new Color(30, 65, 180));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 18));
        add(header);

        // Room Number
        JLabel roomLabel = new JLabel("Room No:");
        roomLabel.setBounds(25, 65, 120, 28);
        add(roomLabel);

        roomNo = new JTextField("RM-305");
        roomNo.setBounds(150, 65, 250, 28);
        add(roomNo);

        // Room Type
        JLabel typeLabel = new JLabel("Room Type:");
        typeLabel.setBounds(25, 105, 120, 28);
        add(typeLabel);

        String[] types = {
                "Deluxe Suite", "Executive Room",
                "Family Suite", "Standard Room"
        };
        roomType = new JComboBox<>(types);
        roomType.setBounds(150, 105, 250, 28);
        add(roomType);

        // Floor
        JLabel floorLabel = new JLabel("Floor:");
        floorLabel.setBounds(25, 145, 120, 28);
        add(floorLabel);

        String[] floors = {
                "1st Floor", "2nd Floor",
                "3rd Floor", "4th Floor"
        };
        floor = new JComboBox<>(floors);
        floor.setBounds(150, 145, 250, 28);
        add(floor);

        // Capacity
        JLabel capacityLabel = new JLabel("Capacity:");
        capacityLabel.setBounds(25, 185, 120, 28);
        add(capacityLabel);

        String[] capacities = {
                "1 Guest", "2 Guests",
                "3 Guests", "4 Guests"
        };
        capacity = new JComboBox<>(capacities);
        capacity.setBounds(150, 185, 250, 28);
        add(capacity);

        // Tariff
        JLabel tariffLabel = new JLabel("Tariff/Night:");
        tariffLabel.setBounds(25, 225, 120, 28);
        add(tariffLabel);

        tariff = new JTextField("4200");
        tariff.setBounds(150, 225, 250, 28);
        add(tariff);

        // Amenities
        JLabel amenitiesLabel = new JLabel("Amenities:");
        amenitiesLabel.setBounds(25, 265, 120, 28);
        add(amenitiesLabel);

        amenities = new JTextField("Wi-Fi, Balcony, AC");
        amenities.setBounds(150, 265, 250, 28);
        add(amenities);

        // Room Inventory Panel
        JPanel inventory = new JPanel();
        inventory.setBounds(425, 65, 190, 200);
        inventory.setBackground(new Color(230, 242, 255));
        inventory.setLayout(new GridLayout(2, 1));

        JLabel suite = new JLabel("SUITE", JLabel.CENTER);
        suite.setFont(new Font("Arial", Font.BOLD, 28));
        suite.setForeground(Color.BLUE);

        JLabel roomInventory = new JLabel("ROOM INVENTORY", JLabel.CENTER);

        inventory.add(suite);
        inventory.add(roomInventory);
        add(inventory);

        // + Add Button
        JButton addButton = new JButton("+ Add");
        addButton.setBounds(20, 320, 190, 35);
        addButton.setBackground(new Color(35, 95, 220));
        addButton.setForeground(Color.WHITE);
        add(addButton);

        // Update Button
        JButton updateButton = new JButton("Update");
        updateButton.setBounds(225, 320, 190, 35);
        updateButton.setBackground(new Color(0, 150, 140));
        updateButton.setForeground(Color.WHITE);
        add(updateButton);

        // Reset Button
        JButton resetButton = new JButton("Reset");
        resetButton.setBounds(430, 320, 190, 35);
        resetButton.setBackground(new Color(220, 40, 40));
        resetButton.setForeground(Color.WHITE);
        add(resetButton);

        // Button Actions
        addButton.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Room details entered successfully!")
        );

        updateButton.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Room details updated in form!")
        );

        resetButton.addActionListener(e -> {
            roomNo.setText("");
            tariff.setText("");
            amenities.setText("");
            roomType.setSelectedIndex(0);
            floor.setSelectedIndex(0);
            capacity.setSelectedIndex(0);
        });

        roomType.addActionListener(e -> {
            String selected=(String) roomType.getSelectedItem();
            if (selected!=null && selected.contains("Suite")){
                suite.setText("Suite");
            }
            else {
                suite.setText("Room");
            }
        });

        // Keep setVisible(true) at the very end!
        setVisible(true);





    }

    public static void main(String[] args) {
        new RoomEntry();
    }
}
 