import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class RoomEntry extends JFrame {
    JTextField roomNo, tariff, amenities;
    JComboBox<String> roomType, floor, capacity;
    private JLabel roomInventory;
    private JLabel suite;
    private final Runnable dataListener = this::refreshInventorySummary;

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

        suite = new JLabel("SUITE", JLabel.CENTER);
        suite.setFont(new Font("Arial", Font.BOLD, 28));
        suite.setForeground(Color.BLUE);

        roomInventory = new JLabel("ROOM INVENTORY", JLabel.CENTER);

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

        // Pressing Enter in Room No loads existing room details if present
        roomNo.addActionListener(e -> loadExistingRoom());

        // Button Actions
        addButton.addActionListener(e -> handleAddRoom());
        updateButton.addActionListener(e -> handleUpdateRoom());

        resetButton.addActionListener(e -> {
            roomNo.setText("");
            tariff.setText("");
            amenities.setText("");
            roomType.setSelectedIndex(0);
            floor.setSelectedIndex(0);
            capacity.setSelectedIndex(0);
        });

        roomType.addActionListener(e -> updateTypeBadge());

        HotelData.addListener(dataListener);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                HotelData.removeListener(dataListener);
            }
        });

        updateTypeBadge();
        refreshInventorySummary();
        setVisible(true);
    }

    private void updateTypeBadge() {
        String selected = (String) roomType.getSelectedItem();
        if (selected != null && selected.contains("Suite")) {
            suite.setText("SUITE");
        } else {
            suite.setText("ROOM");
        }
    }

    private void refreshInventorySummary() {
        roomInventory.setText("<html><center>ROOM INVENTORY<br>Total: "
                + HotelData.getTotalRooms()
                + " | Free: " + HotelData.getAvailableRooms() + "</center></html>");
    }

    private void loadExistingRoom() {
        HotelData.Room existing = HotelData.findRoom(roomNo.getText());
        if (existing != null) {
            roomType.setSelectedItem(existing.getRoomType());
            floor.setSelectedItem(existing.getFloor());
            capacity.setSelectedItem(existing.getCapacity());
            tariff.setText(String.valueOf(Math.round(existing.getTariff())));
            amenities.setText(existing.getAmenities());
        }
    }

    private Double parseValidTariff() {
        String raw = tariff.getText().trim();
        try {
            double value = Double.parseDouble(raw);
            if (value <= 0) {
                JOptionPane.showMessageDialog(this, "Tariff must be greater than zero.",
                        "Validation Error", JOptionPane.WARNING_MESSAGE);
                return null;
            }
            return value;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric tariff.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return null;
        }
    }

    private void handleAddRoom() {
        String rNo = roomNo.getText().trim().toUpperCase();
        if (rNo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Room No.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Double rate = parseValidTariff();
        if (rate == null) {
            return;
        }

        HotelData.Room newRoom = new HotelData.Room(
                rNo,
                (String) roomType.getSelectedItem(),
                (String) floor.getSelectedItem(),
                (String) capacity.getSelectedItem(),
                rate,
                amenities.getText().trim(),
                "Available"
        );

        if (!HotelData.addRoom(newRoom)) {
            JOptionPane.showMessageDialog(this,
                    "Room " + rNo + " already exists! Click 'Update' to modify it or enter a new Room No.",
                    "Duplicate Room", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Room " + rNo + " added to inventory successfully!",
                "Room Added", JOptionPane.INFORMATION_MESSAGE);
    }

    private void handleUpdateRoom() {
        String rNo = roomNo.getText().trim().toUpperCase();
        if (rNo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Room No. to update.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Double rate = parseValidTariff();
        if (rate == null) {
            return;
        }

        boolean updated = HotelData.updateRoom(
                rNo,
                (String) roomType.getSelectedItem(),
                (String) floor.getSelectedItem(),
                (String) capacity.getSelectedItem(),
                rate,
                amenities.getText().trim()
        );

        if (!updated) {
            JOptionPane.showMessageDialog(this,
                    "Room " + rNo + " was not found. Click '+ Add' to add it first.",
                    "Room Not Found", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Room " + rNo + " details updated successfully!",
                "Room Updated", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RoomEntry::new);
    }
}
