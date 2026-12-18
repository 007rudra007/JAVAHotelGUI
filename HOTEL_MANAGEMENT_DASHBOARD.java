import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class HOTEL_MANAGEMENT_DASHBOARD extends JFrame {

    private JLabel totalRoomsValue;
    private JLabel availableValue;
    private JLabel occupiedValue;
    private JLabel checkOutsValue;

    private JButton dashboardBtn;
    private JButton bookingsBtn;

    private CardLayout contentCardLayout;
    private JPanel contentPanel;

    private DefaultTableModel roomsTableModel;
    private DefaultTableModel bookingsTableModel;
    private JTable bookingsTable;

    private final Runnable dataListener = this::refreshDashboard;

    public HOTEL_MANAGEMENT_DASHBOARD() {
        setTitle("Hotel Dashboard");
        setSize(1020, 610);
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

        dashboardBtn = new JButton("Dashboard");
        JButton rooms = new JButton("Rooms");
        JButton guests = new JButton("Guests");
        bookingsBtn = new JButton("Bookings");
        JButton schedule = new JButton("Stay Schedule");
        JButton invoices = new JButton("Invoices");
        JButton logout = new JButton("Logout");

        sidebar.add(dashboardBtn);
        sidebar.add(rooms);
        sidebar.add(guests);
        sidebar.add(bookingsBtn);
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

        totalRoomsValue = addCard("Total Rooms", "0", new Color(190, 220, 255), 225);
        availableValue = addCard("Available", "0", new Color(185, 245, 205), 422);
        occupiedValue = addCard("Occupied", "0", new Color(255, 220, 180), 619);
        checkOutsValue = addCard("Check-Outs", "0", new Color(230, 210, 250), 816);

        // Bottom live panel switching between Room Overview (Dashboard) and Bookings
        contentCardLayout = new CardLayout();
        contentPanel = new JPanel(contentCardLayout);
        contentPanel.setBounds(225, 325, 765, 235);
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(new LineBorder(new Color(220, 225, 235), 1));
        contentPanel.add(createOverviewPanel(), "OVERVIEW");
        contentPanel.add(createBookingsPanel(), "BOOKINGS");
        add(contentPanel);

        // Wire sidebar navigation
        dashboardBtn.addActionListener(e -> showOverviewTab());
        rooms.addActionListener(e -> HotelNavigator.openRooms());
        guests.addActionListener(e -> HotelNavigator.openGuests());
        bookingsBtn.addActionListener(e -> showBookingsTab());
        schedule.addActionListener(e -> HotelNavigator.openStaySchedule());
        invoices.addActionListener(e -> HotelNavigator.openBilling());
        logout.addActionListener(e -> handleLogout());

        HotelNavigator.registerDashboard(this);
        HotelData.addListener(dataListener);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                HotelData.removeListener(dataListener);
            }
        });

        refreshDashboard();
        showOverviewTab();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JLabel addCard(String title, String value, Color color, int x) {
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
        return number;
    }

    private JPanel createOverviewPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        JLabel title = new JLabel("Room Inventory & Availability");
        title.setFont(new Font("Arial", Font.BOLD, 15));
        topBar.add(title, BorderLayout.WEST);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setBackground(Color.WHITE);
        JButton addRoomBtn = new JButton("+ Add Room");
        JButton addGuestBtn = new JButton("+ Register Guest");
        JButton newBookingBtn = new JButton("New Booking");
        addRoomBtn.addActionListener(e -> HotelNavigator.openRooms());
        addGuestBtn.addActionListener(e -> HotelNavigator.openGuests());
        newBookingBtn.addActionListener(e -> HotelNavigator.openStaySchedule());
        actions.add(addRoomBtn);
        actions.add(addGuestBtn);
        actions.add(newBookingBtn);
        topBar.add(actions, BorderLayout.EAST);

        roomsTableModel = createReadOnlyModel(new String[]{
                "Room No", "Room Type", "Floor", "Capacity", "Tariff (\u20B9)", "Amenities", "Status"
        });
        JTable roomsTable = new JTable(roomsTableModel);
        roomsTable.setRowHeight(24);
        roomsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        panel.add(topBar, BorderLayout.NORTH);
        panel.add(new JScrollPane(roomsTable), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createBookingsPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        JLabel title = new JLabel("Bookings & Active Stays");
        title.setFont(new Font("Arial", Font.BOLD, 15));
        topBar.add(title, BorderLayout.WEST);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setBackground(Color.WHITE);
        JButton newReserveBtn = new JButton("New Reservation");
        JButton checkOutBtn = new JButton("Check-Out Selected");
        JButton openBillingBtn = new JButton("Open Billing");

        newReserveBtn.addActionListener(e -> HotelNavigator.openStaySchedule());
        checkOutBtn.addActionListener(e -> checkOutSelectedRow());
        openBillingBtn.addActionListener(e -> HotelNavigator.openBilling());

        actions.add(newReserveBtn);
        actions.add(checkOutBtn);
        actions.add(openBillingBtn);
        topBar.add(actions, BorderLayout.EAST);

        bookingsTableModel = createReadOnlyModel(new String[]{
                "Guest", "Room No", "Room Type", "Check-In", "Check-Out", "Nights", "Bill (\u20B9)", "Status"
        });
        bookingsTable = new JTable(bookingsTableModel);
        bookingsTable.setRowHeight(24);
        bookingsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        panel.add(topBar, BorderLayout.NORTH);
        panel.add(new JScrollPane(bookingsTable), BorderLayout.CENTER);
        return panel;
    }

    private DefaultTableModel createReadOnlyModel(String[] columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private void showOverviewTab() {
        contentCardLayout.show(contentPanel, "OVERVIEW");
        dashboardBtn.setBackground(new Color(220, 235, 255));
        bookingsBtn.setBackground(null);
    }

    private void showBookingsTab() {
        contentCardLayout.show(contentPanel, "BOOKINGS");
        bookingsBtn.setBackground(new Color(220, 235, 255));
        dashboardBtn.setBackground(null);
    }

    private void checkOutSelectedRow() {
        int row = bookingsTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this,
                    "Please select a Checked-In booking row first.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String guestName = (String) bookingsTableModel.getValueAt(row, 0);
        String roomNo = (String) bookingsTableModel.getValueAt(row, 1);
        String status = (String) bookingsTableModel.getValueAt(row, 7);

        if (!"Checked-In".equalsIgnoreCase(status)) {
            JOptionPane.showMessageDialog(this,
                    guestName + " is already checked out.",
                    "Check-Out", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        if (HotelData.checkOutBooking(guestName, roomNo)) {
            JOptionPane.showMessageDialog(this,
                    guestName + " checked out from " + roomNo + ". Room is now Available.",
                    "Check-Out Completed", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleLogout() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            HotelNavigator.logoutToLogin();
        }
    }

    public void refreshDashboard() {
        totalRoomsValue.setText(String.valueOf(HotelData.getTotalRooms()));
        availableValue.setText(String.valueOf(HotelData.getAvailableRooms()));
        occupiedValue.setText(String.valueOf(HotelData.getOccupiedRooms()));
        checkOutsValue.setText(String.valueOf(HotelData.getCheckOutsCount()));

        roomsTableModel.setRowCount(0);
        for (HotelData.Room r : HotelData.getRooms()) {
            roomsTableModel.addRow(new Object[]{
                    r.getRoomNo(),
                    r.getRoomType(),
                    r.getFloor(),
                    r.getCapacity(),
                    HotelData.formatRupees(r.getTariff()),
                    r.getAmenities(),
                    r.getStatus()
            });
        }

        bookingsTableModel.setRowCount(0);
        for (HotelData.Booking b : HotelData.getBookings()) {
            bookingsTableModel.addRow(new Object[]{
                    b.getGuestName(),
                    b.getRoomNo(),
                    b.getRoomType(),
                    b.getCheckIn(),
                    b.getCheckOut(),
                    b.getNights(),
                    HotelData.formatRupees(b.getTotalBill()),
                    b.getStatus()
            });
        }
    }

    public static void main(String[] cp) {
        SwingUtilities.invokeLater(HOTEL_MANAGEMENT_DASHBOARD::new);
    }
}
