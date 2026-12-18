import javax.swing.SwingUtilities;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * In-memory shared data store linking all hotel GUI screens without any database.
 */
public final class HotelData {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static final class Room {
        private final String roomNo;
        private String roomType;
        private String floor;
        private String capacity;
        private double tariff;
        private String amenities;
        private String status; // "Available" or "Occupied"

        public Room(String roomNo, String roomType, String floor, String capacity,
                    double tariff, String amenities, String status) {
            this.roomNo = roomNo;
            this.roomType = roomType;
            this.floor = floor;
            this.capacity = capacity;
            this.tariff = tariff;
            this.amenities = amenities;
            this.status = status;
        }

        public String getRoomNo() { return roomNo; }
        public String getRoomType() { return roomType; }
        public void setRoomType(String roomType) { this.roomType = roomType; }
        public String getFloor() { return floor; }
        public void setFloor(String floor) { this.floor = floor; }
        public String getCapacity() { return capacity; }
        public void setCapacity(String capacity) { this.capacity = capacity; }
        public double getTariff() { return tariff; }
        public void setTariff(double tariff) { this.tariff = tariff; }
        public String getAmenities() { return amenities; }
        public void setAmenities(String amenities) { this.amenities = amenities; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }

    public static final class Guest {
        private final String name;
        private final String email;
        private final String phone;
        private final String idProofType;
        private final String guestCount;
        private final String idFileName;

        public Guest(String name, String email, String phone, String idProofType,
                     String guestCount, String idFileName) {
            this.name = name;
            this.email = email;
            this.phone = phone;
            this.idProofType = idProofType;
            this.guestCount = guestCount;
            this.idFileName = idFileName;
        }

        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getPhone() { return phone; }
        public String getIdProofType() { return idProofType; }
        public String getGuestCount() { return guestCount; }
        public String getIdFileName() { return idFileName; }
    }

    public static final class Booking {
        private final String guestName;
        private final String roomNo;
        private final String roomType;
        private final String checkIn;
        private final String checkOut;
        private final long nights;
        private final double totalBill;
        private String status; // "Checked-In" or "Checked-Out"

        public Booking(String guestName, String roomNo, String roomType, String checkIn,
                       String checkOut, long nights, double totalBill, String status) {
            this.guestName = guestName;
            this.roomNo = roomNo;
            this.roomType = roomType;
            this.checkIn = checkIn;
            this.checkOut = checkOut;
            this.nights = nights;
            this.totalBill = totalBill;
            this.status = status;
        }

        public String getGuestName() { return guestName; }
        public String getRoomNo() { return roomNo; }
        public String getRoomType() { return roomType; }
        public String getCheckIn() { return checkIn; }
        public String getCheckOut() { return checkOut; }
        public long getNights() { return nights; }
        public double getTotalBill() { return totalBill; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }

    private static final List<Room> ROOMS = new ArrayList<>();
    private static final List<Guest> GUESTS = new ArrayList<>();
    private static final List<Booking> BOOKINGS = new ArrayList<>();
    private static final List<Runnable> LISTENERS = new ArrayList<>();

    static {
        seedInitialData();
    }

    private HotelData() {
    }

    private static void seedInitialData() {
        ROOMS.add(new Room("RM-305", "Deluxe Suite", "3rd Floor", "2 Guests", 4200, "Wi-Fi, Balcony, AC", "Occupied"));
        ROOMS.add(new Room("RM-208", "Executive Room", "2nd Floor", "2 Guests", 3500, "Wi-Fi, AC, Work Desk", "Occupied"));
        ROOMS.add(new Room("RM-401", "Family Suite", "4th Floor", "4 Guests", 4200, "Wi-Fi, Balcony, Kitchenette", "Occupied"));
        ROOMS.add(new Room("RM-101", "Standard Room", "1st Floor", "2 Guests", 2500, "Wi-Fi, AC", "Available"));
        ROOMS.add(new Room("RM-102", "Standard Room", "1st Floor", "2 Guests", 2500, "Wi-Fi, AC", "Available"));
        ROOMS.add(new Room("RM-205", "Executive Room", "2nd Floor", "2 Guests", 3500, "Wi-Fi, AC, TV", "Available"));
        ROOMS.add(new Room("RM-306", "Deluxe Suite", "3rd Floor", "3 Guests", 4500, "Wi-Fi, Balcony, Mini Bar", "Available"));
        ROOMS.add(new Room("RM-402", "Family Suite", "4th Floor", "4 Guests", 4800, "Wi-Fi, Balcony, Kitchenette", "Available"));

        GUESTS.add(new Guest("Vikram Mehta", "vikram.mehta@example.com", "9876543210", "Aadhaar Card", "2 Adult", "aadhaar_vikram.pdf"));
        GUESTS.add(new Guest("Rahul Sharma", "rahul.sharma@example.com", "9876543211", "Passport", "1 Adult", "passport_rahul.pdf"));
        GUESTS.add(new Guest("Neha Kapoor", "neha.kapoor@example.com", "9876543212", "PAN Card", "2 Adult", "pan_neha.pdf"));
        GUESTS.add(new Guest("Kabir Sen", "kabir.sen@example.com", "9876543213", "Driving License", "4 Adult", "dl_kabir.pdf"));

        BOOKINGS.add(new Booking("Vikram Mehta", "RM-305", "Deluxe Suite", "04-12-2026", "07-12-2026", 3, 12600, "Checked-In"));
        BOOKINGS.add(new Booking("Neha Kapoor", "RM-208", "Executive Room", "05-12-2026", "07-12-2026", 2, 7000, "Checked-In"));
        BOOKINGS.add(new Booking("Kabir Sen", "RM-401", "Family Suite", "04-12-2026", "07-12-2026", 3, 12600, "Checked-In"));
        BOOKINGS.add(new Booking("Ananya Verma", "RM-101", "Standard Room", "01-12-2026", "03-12-2026", 2, 5000, "Checked-Out"));
    }

    public static synchronized void addListener(Runnable listener) {
        if (listener != null && !LISTENERS.contains(listener)) {
            LISTENERS.add(listener);
        }
    }

    public static synchronized void removeListener(Runnable listener) {
        LISTENERS.remove(listener);
    }

    private static void notifyListeners() {
        List<Runnable> snapshot;
        synchronized (HotelData.class) {
            snapshot = new ArrayList<>(LISTENERS);
        }
        Runnable fire = () -> {
            for (Runnable r : snapshot) {
                r.run();
            }
        };
        if (SwingUtilities.isEventDispatchThread()) {
            fire.run();
        } else {
            SwingUtilities.invokeLater(fire);
        }
    }

    public static synchronized List<Room> getRooms() {
        return Collections.unmodifiableList(new ArrayList<>(ROOMS));
    }

    public static synchronized List<Guest> getGuests() {
        return Collections.unmodifiableList(new ArrayList<>(GUESTS));
    }

    public static synchronized List<Booking> getBookings() {
        return Collections.unmodifiableList(new ArrayList<>(BOOKINGS));
    }

    public static synchronized List<Booking> getActiveBookings() {
        List<Booking> active = new ArrayList<>();
        for (Booking b : BOOKINGS) {
            if ("Checked-In".equals(b.getStatus())) {
                active.add(b);
            }
        }
        return active;
    }

    public static synchronized int getTotalRooms() {
        return ROOMS.size();
    }

    public static synchronized int getAvailableRooms() {
        int count = 0;
        for (Room r : ROOMS) {
            if ("Available".equalsIgnoreCase(r.getStatus())) {
                count++;
            }
        }
        return count;
    }

    public static synchronized int getOccupiedRooms() {
        int count = 0;
        for (Room r : ROOMS) {
            if ("Occupied".equalsIgnoreCase(r.getStatus())) {
                count++;
            }
        }
        return count;
    }

    public static synchronized int getCheckOutsCount() {
        int count = 0;
        for (Booking b : BOOKINGS) {
            if ("Checked-Out".equalsIgnoreCase(b.getStatus())) {
                count++;
            }
        }
        return count;
    }

    public static synchronized Room findRoom(String roomNo) {
        if (roomNo == null) return null;
        String needle = roomNo.trim();
        for (Room r : ROOMS) {
            if (r.getRoomNo().equalsIgnoreCase(needle)) {
                return r;
            }
        }
        return null;
    }

    public static synchronized String findFirstAvailableRoomNo(String roomType) {
        for (Room r : ROOMS) {
            if ("Available".equalsIgnoreCase(r.getStatus())
                    && (roomType == null || r.getRoomType().equalsIgnoreCase(roomType))) {
                return r.getRoomNo();
            }
        }
        return "";
    }

    public static synchronized List<String> getAvailableRoomNumbers(String roomType) {
        List<String> list = new ArrayList<>();
        for (Room r : ROOMS) {
            if ("Available".equalsIgnoreCase(r.getStatus())
                    && (roomType == null || r.getRoomType().equalsIgnoreCase(roomType))) {
                list.add(r.getRoomNo());
            }
        }
        return list;
    }

    public static synchronized boolean addRoom(Room room) {
        if (findRoom(room.getRoomNo()) != null) {
            return false;
        }
        ROOMS.add(room);
        notifyListeners();
        return true;
    }

    public static synchronized boolean updateRoom(String roomNo, String roomType, String floor,
                                                String capacity, double tariff, String amenities) {
        Room existing = findRoom(roomNo);
        if (existing == null) {
            return false;
        }
        existing.setRoomType(roomType);
        existing.setFloor(floor);
        existing.setCapacity(capacity);
        existing.setTariff(tariff);
        existing.setAmenities(amenities);
        notifyListeners();
        return true;
    }

    public static synchronized boolean registerGuest(Guest guest) {
        for (Guest g : GUESTS) {
            if (g.getName().equalsIgnoreCase(guest.getName().trim())) {
                return false;
            }
        }
        GUESTS.add(guest);
        notifyListeners();
        return true;
    }

    public static synchronized List<String> getGuestNames() {
        List<String> names = new ArrayList<>();
        for (Guest g : GUESTS) {
            names.add(g.getName());
        }
        return names;
    }

    public static synchronized List<String> getRoomTypes() {
        List<String> types = new ArrayList<>();
        types.add("Deluxe Suite");
        types.add("Executive Room");
        types.add("Family Suite");
        types.add("Standard Room");
        for (Room r : ROOMS) {
            if (!types.contains(r.getRoomType())) {
                types.add(r.getRoomType());
            }
        }
        return types;
    }

    public static double defaultTariffForType(String roomType) {
        if (roomType == null) return 3000;
        switch (roomType) {
            case "Deluxe Suite": return 4200;
            case "Executive Room": return 3500;
            case "Family Suite": return 4200;
            case "Standard Room": return 2500;
            default: return 3000;
        }
    }

    /**
     * Parses dd-MM-yyyy dates and returns night count, or -1 if invalid / checkOut <= checkIn.
     */
    public static long calculateNights(String checkInStr, String checkOutStr) {
        try {
            LocalDate inDate = LocalDate.parse(checkInStr.trim(), DATE_FMT);
            LocalDate outDate = LocalDate.parse(checkOutStr.trim(), DATE_FMT);
            long days = ChronoUnit.DAYS.between(inDate, outDate);
            return days > 0 ? days : -1;
        } catch (DateTimeParseException ex) {
            return -1;
        }
    }

    /**
     * Reserves a room in memory. Returns null on success, or an error message if blocked.
     */
    public static synchronized String reserveRoom(String guestName, String roomType,
                                                  String checkIn, String checkOut, String roomNo) {
        String cleanRoomNo = roomNo.trim().toUpperCase();
        long nights = calculateNights(checkIn, checkOut);
        if (nights <= 0) {
            return "Please enter valid dates in dd-MM-yyyy format (Check-Out must be after Check-In).";
        }

        Room room = findRoom(cleanRoomNo);
        if (room != null && "Occupied".equalsIgnoreCase(room.getStatus())) {
            Booking activeHolder = findActiveBookingForRoom(cleanRoomNo);
            if (activeHolder != null && !activeHolder.getGuestName().equalsIgnoreCase(guestName)) {
                return "Room " + cleanRoomNo + " is currently occupied by " + activeHolder.getGuestName()
                        + ". Choose an available room or check out the current guest first.";
            }
            if (activeHolder != null) {
                BOOKINGS.remove(activeHolder);
            }
        }

        double tariff = (room != null) ? room.getTariff() : defaultTariffForType(roomType);
        if (room == null) {
            room = new Room(cleanRoomNo, roomType, "1st Floor", "2 Guests", tariff, "Wi-Fi, AC", "Occupied");
            ROOMS.add(room);
        } else {
            room.setStatus("Occupied");
        }

        double totalBill = nights * tariff;
        BOOKINGS.add(0, new Booking(guestName, room.getRoomNo(), room.getRoomType(),
                checkIn.trim(), checkOut.trim(), nights, totalBill, "Checked-In"));
        notifyListeners();
        return null;
    }

    private static Booking findActiveBookingForRoom(String roomNo) {
        for (Booking b : BOOKINGS) {
            if ("Checked-In".equalsIgnoreCase(b.getStatus())
                    && b.getRoomNo().equalsIgnoreCase(roomNo)) {
                return b;
            }
        }
        return null;
    }

    public static synchronized boolean checkOutBooking(String guestName, String roomNo) {
        for (Booking b : BOOKINGS) {
            if ("Checked-In".equalsIgnoreCase(b.getStatus())
                    && b.getGuestName().equalsIgnoreCase(guestName)
                    && b.getRoomNo().equalsIgnoreCase(roomNo)) {
                b.setStatus("Checked-Out");
                Room room = findRoom(roomNo);
                if (room != null) {
                    room.setStatus("Available");
                }
                notifyListeners();
                return true;
            }
        }
        return false;
    }

    public static String formatRupees(double amount) {
        long rounded = Math.round(amount);
        return String.format("%,d", rounded);
    }
}
