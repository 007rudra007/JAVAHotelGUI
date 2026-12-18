import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.net.URL;

public class GuestReg extends JFrame {
    JTextField name, email, phone, fileName;
    JComboBox<String> idProof, guests;
    private String lastRegisteredGuest;

    public GuestReg() {
        setTitle("Guest Registration");
        setSize(650, 420);

        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel Header = new JLabel("  Guest Registration");
        Header.setBounds(10, 10, 615, 35);
        Header.setOpaque(true);
        Header.setBackground(new Color(10, 65, 180));
        Header.setForeground(Color.WHITE);
        Header.setFont(new Font("Arial", Font.BOLD, 18));
        add(Header);

        JLabel nameL = new JLabel("Name:");
        nameL.setBounds(27, 50, 65, 35);
        add(nameL);

        JLabel emailL = new JLabel("Email:");
        emailL.setBounds(27, 80, 65, 35);
        add(emailL);

        JLabel phoneL = new JLabel("Phone:");
        phoneL.setBounds(27, 110, 65, 35);
        add(phoneL);

        name = new JTextField();
        name.setBounds(100, 50, 270, 28);
        add(name);

        email = new JTextField();
        email.setBounds(100, 80, 270, 28);
        add(email);

        phone = new JTextField();
        phone.setBounds(100, 110, 270, 28);
        add(phone);

        JLabel idPL = new JLabel("ID Type:");
        idPL.setBounds(27, 140, 65, 35);
        add(idPL);
        String[] proofs = {
                "Aadhaar Card", "Passport",
                "PAN Card", "Driving License"
        };

        idProof = new JComboBox<>(proofs);
        idProof.setBounds(100, 145, 270, 28);
        add(idProof);

        JLabel guest = new JLabel("Guests:");
        guest.setBounds(27, 180, 65, 35);
        add(guest);
        String[] guestt = new String[]{
                "1 Adult", "2 Adult",
                "3 Adult", "4 Adult", "More then 4"
        };
        guests = new JComboBox<>(guestt);
        guests.setBounds(100, 180, 270, 28);
        add(guests);

        JLabel ScanId = new JLabel("ID Proof:");
        ScanId.setBounds(27, 210, 65, 30);
        add(ScanId);

        JButton chooseFile = new JButton("Choose File");
        chooseFile.setBounds(100, 210, 115, 28);
        add(chooseFile);

        JButton Register = new JButton("Register");
        Register.setBounds(140, 260, 110, 28);
        add(Register);
        Register.setBackground(new Color(43, 199, 253));

        JButton ResetButt = new JButton("Reset");
        ResetButt.setBounds(400, 260, 110, 28);
        add(ResetButt);
        ResetButt.setBackground(Color.RED);
        ResetButt.setForeground(Color.WHITE);

        JButton bookStayBtn = new JButton("Book Stay ->");
        bookStayBtn.setBounds(140, 305, 130, 28);
        bookStayBtn.setBackground(new Color(10, 65, 180));
        bookStayBtn.setForeground(Color.WHITE);
        add(bookStayBtn);

        JButton closeBtn = new JButton("Close");
        closeBtn.setBounds(400, 305, 110, 28);
        add(closeBtn);

        fileName = new JTextField();
        fileName.setBounds(220, 214, 150, 22);
        fileName.setEditable(false);
        add(fileName);

        ImageIcon icon = loadGuestIcon();
        if (icon != null && icon.getIconWidth() > 0) {
            Image scaledImage = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            JLabel label = new JLabel(new ImageIcon(scaledImage));
            label.setBounds(430, 60, 150, 150);
            add(label);
        }

        JLabel guestic = new JLabel("Hi, Guest!!");
        guestic.setBounds(470, 220, 100, 35);
        add(guestic);

        // CHOOSE FILE ACTION LISTENER
        chooseFile.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = chooser.getSelectedFile();
                fileName.setText(selectedFile.getName());
            }
        });

        // REGISTER ACTION LISTENER
        Register.addActionListener(e -> {
            String n = name.getText().trim();
            String em = email.getText().trim();
            String ph = phone.getText().trim();

            if (n.isEmpty() || em.isEmpty() || ph.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all the fields!",
                        "Validation Error",
                        JOptionPane.WARNING_MESSAGE
                );
            } else if (!em.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid email address!",
                        "Validation Error",
                        JOptionPane.WARNING_MESSAGE
                );
            } else {
                HotelData.Guest newGuest = new HotelData.Guest(
                        n,
                        em,
                        ph,
                        (String) idProof.getSelectedItem(),
                        (String) guests.getSelectedItem(),
                        fileName.getText().trim()
                );

                boolean added = HotelData.registerGuest(newGuest);
                lastRegisteredGuest = n;

                if (!added) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Guest \"" + n + "\" is already registered!\nYou can proceed directly to Stay Schedule.",
                            "Already Registered",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "Registration Successful!\n\n" +
                                    "Name: " + n +
                                    "\nEmail: " + em +
                                    "\nPhone: " + ph +
                                    "\nID Proof: " + idProof.getSelectedItem() +
                                    "\nGuests: " + guests.getSelectedItem() +
                                    "\nFile: " + fileName.getText() +
                                    "\n\nGuest added to Stay Schedule dropdown.",
                            "Registration Details",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }
        });

        // RESET ACTION LISTENER
        ResetButt.addActionListener(e -> {
            name.setText("");
            email.setText("");
            phone.setText("");
            fileName.setText("");
            idProof.setSelectedIndex(0);
            guests.setSelectedIndex(0);

            JOptionPane.showMessageDialog(
                    this,
                    "All fields have been reset!"
            );
        });

        bookStayBtn.addActionListener(e -> {
            String targetGuest = lastRegisteredGuest != null && !lastRegisteredGuest.isEmpty()
                    ? lastRegisteredGuest
                    : name.getText().trim();
            HotelNavigator.openStaySchedule(targetGuest.isEmpty() ? null : targetGuest);
        });

        closeBtn.addActionListener(e -> dispose());

        setVisible(true);
    }

    private ImageIcon loadGuestIcon() {
        File direct = new File("image.png");
        if (direct.exists()) {
            return new ImageIcon(direct.getAbsolutePath());
        }
        File nested = new File("JAVAHotelGUI/image.png");
        if (nested.exists()) {
            return new ImageIcon(nested.getAbsolutePath());
        }
        URL resource = GuestReg.class.getResource("image.png");
        if (resource != null) {
            return new ImageIcon(resource);
        }
        return null;
    }

    public static void main(String[] arg) {
        SwingUtilities.invokeLater(GuestReg::new);
    }
}
