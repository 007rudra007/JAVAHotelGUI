import javax.swing.*;
import java.awt.*;
import java.io.File;

public class GuestReg extends JFrame{
    JTextField name,email,phone,fileName,mro4;
    JComboBox<String> idProof,guests;
    GuestReg(){
            setTitle("Guest Registration");
            setSize(650,420);

            setLocationRelativeTo(null);
            setLayout(null);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JLabel Header = new JLabel("  Guest Registration");
            Header.setBounds(10,10,615,35);
            Header.setOpaque(true);
            Header.setBackground(new Color(10,65,180));
            Header.setForeground(Color.WHITE);
            Header.setFont(new Font("Arial",Font.BOLD,18));
            add(Header);

            JLabel nameL=new JLabel("Name:");
            nameL.setBounds(27,50,50,35);
            add(nameL);

            JLabel emailL=new JLabel("Email:");
            emailL.setBounds(27,80,50,35);
            add(emailL);

            JLabel phoneL=new JLabel("Phone:");
            phoneL.setBounds(27,110,50,35);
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

        JLabel idPL=new JLabel();
        idPL.setBounds(27,140,50,35);
        add(idPL);
        String[] proofs = {
                 "Aadhaar Card","Passport",
                "PAN Card", "Driving License"
        };

        idProof=new JComboBox<String>(proofs);
        idProof.setBounds(100, 145, 270, 28);
        add(idProof);

        JLabel guest=new JLabel(" Guests:");
        guest.setBounds(25,180,50,35);
        add(guest);
        String[] guestt;
        guestt = new String[]{
                "1 Adult", "2 Adult",
                "3 Adult", "4 Adult","More then 4"
        };
        guests=new JComboBox<String>(guestt);
        guests.setBounds(100, 180, 270, 28);
        add(guests);

        //mro4=new JTextField("");
        //mro4.setBounds(380,183,30,25);
        //add(mro4);

        JLabel ScanId=new JLabel(" ID Proof:");
        ScanId.setBounds(25,210,60,30);
        add(ScanId);

        JButton chooseFile = new JButton("Choose File");
        chooseFile.setBounds(100, 210, 115, 28);
        add(chooseFile);

        JButton Register = new JButton("Register 👍");
        Register.setBounds(140, 260, 100, 28);
        add(Register);
        Register.setBackground(new Color(43,199,253));

        JButton ResetButt = new JButton("Reset ❌");
        ResetButt.setBounds(400, 260, 100, 28);
        add(ResetButt);
        ResetButt.setBackground(Color.RED);

        fileName = new JTextField();
        fileName.setBounds(220, 218, 100, 20);
        fileName.setEditable(false);
        add(fileName);


        ImageIcon icon = new ImageIcon("image.png");
        Image scaledImage = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        Icon resizedIcon = new ImageIcon(scaledImage);

        JLabel label = new JLabel(resizedIcon);
        label.setBounds(430, 60, 150, 150); 
        add(label);
        JLabel guestic=new JLabel("Hi,Guest!!");
        guestic.setBounds(450,220,100,35);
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
            }
            else if (!em.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address!"
                );
            }
            else {
                JOptionPane.showMessageDialog(
                    this,
                    "Registration Successful!\n\n" +
                    "Name: " + n +
                    "\nEmail: " + em +
                    "\nPhone: " + ph +
                    "\nID Proof: " + idProof.getSelectedItem() +
                    "\nGuests: " + guests.getSelectedItem() +
                    "\nFile: " + fileName.getText(),
                    "Registration Details",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        //RESET ACTION LISTENER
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

        setVisible(true);
    }

    public static void main(String arg[]){
        GuestReg gu=new GuestReg();
    }
}

