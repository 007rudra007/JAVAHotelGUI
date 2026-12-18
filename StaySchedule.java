
import javax.swing.*;
import java.awt.*;

class StaySchedule extends JFrame {

    StaySchedule() {

        setTitle("Stay Schedule");
        setSize(500, 320);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        
        JPanel p = new JPanel();
        p.setBounds(20, 20, 450, 250);
        p.setBackground(new Color(230, 240, 255));
        p.setLayout(null);
        add(p);

        
        JLabel title = new JLabel("Stay Schedule");
        title.setBounds(10, 10, 430, 28);
        title.setBackground(new Color(35, 75, 160));
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 15));
        title.setOpaque(true);
        p.add(title);

    
        JLabel l1 = new JLabel("Guest:");
        l1.setBounds(30, 50, 100, 25);
        p.add(l1);

        JComboBox<String> guest = new JComboBox<>(
            new String[]{"Vikram Mehta", "Rahul Sharma"}
        );
        guest.setBounds(140, 50, 250, 25);
        p.add(guest);

    
        JLabel l2 = new JLabel("Room Type:");
        l2.setBounds(30, 85, 100, 25);
        p.add(l2);

        JComboBox<String> room = new JComboBox<>(
            new String[]{"Deluxe Suite", "Standard Room"}
        );

        room.setBounds(140, 85, 250, 25);
        p.add(room);

        
        JLabel l3 = new JLabel("Check-In:");
        l3.setBounds(30, 120, 100, 25);
        p.add(l3);

        JTextField in = new JTextField("04-12-2026");
        in.setBounds(140, 120, 250, 25);
        p.add(in);

        JLabel l4 = new JLabel("Check-Out:");
        l4.setBounds(30, 155, 100, 25);
        p.add(l4);

        JTextField out = new JTextField("07-12-2026");
        out.setBounds(140, 155, 250, 25);
        p.add(out);

        JLabel l5 = new JLabel("Room No.:");
        l5.setBounds(30, 190, 100, 25);
        p.add(l5);

        JTextField rno = new JTextField("RM-305");
        rno.setBounds(140, 190, 250, 25);
        p.add(rno);

        JButton reserve = new JButton("Reserve");
        reserve.setBounds(140, 220, 110, 27);
        reserve.setBackground(new Color(35, 75, 200));
        reserve.setForeground(Color.WHITE);
        reserve.setFocusPainted(false);
        p.add(reserve);

        JButton reset = new JButton("Reset");
        reset.setBounds(270, 220, 110, 27);
        reset.setBackground(new Color(200, 55, 55));
        reset.setForeground(Color.WHITE);
        reset.setFocusPainted(false);
        p.add(reset);

        reserve.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Reservation Successful!");
        });

        reset.addActionListener(e -> {
            guest.setSelectedIndex(0);
            room.setSelectedIndex(0);
            in.setText("");
            out.setText("");
            rno.setText("");
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new StaySchedule();
    }
}

