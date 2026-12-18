import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class CheckedInGuestsBilling extends JFrame {

    public CheckedInGuestsBilling() {
        setTitle("Checked-In Guests & Billing");
        setSize(860, 290);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen

        Color headerBlue = new Color(20, 70, 180);
        Color buttonBlue = new Color(25, 85, 200);
        Color borderGray = new Color(210, 215, 225);

        // Main outer container
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new EmptyBorder(10, 12, 16, 12));

        // 1. Top Blue Header Bar
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        headerPanel.setBackground(headerBlue);
        JLabel headerLabel = new JLabel("\u2605 Checked-In Guests & Billing");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        headerPanel.add(headerLabel);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // 2. Center Body Area (Left Star | Middle Card | Right Button)
        JPanel bodyPanel = new JPanel(new BorderLayout(24, 0));
        bodyPanel.setBackground(Color.WHITE);
        bodyPanel.setBorder(new EmptyBorder(18, 22, 12, 18));

        // --- Left Section: Star Icon + Label ---
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(Color.WHITE);

        StarPanel star = new StarPanel();
        star.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel summaryLabel = new JLabel("<html><center>Active Stays<br>&amp; Summary</center></html>");
        summaryLabel.setForeground(headerBlue);
        summaryLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        summaryLabel.setHorizontalAlignment(SwingConstants.CENTER);
        summaryLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(star);
        leftPanel.add(Box.createVerticalStrut(6));
        leftPanel.add(summaryLabel);
        leftPanel.add(Box.createVerticalGlue());

        bodyPanel.add(leftPanel, BorderLayout.WEST);

        // --- Center Section: Guest List Card ---
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBorder(new CompoundBorder(
                new LineBorder(borderGray, 1, true),
                new EmptyBorder(18, 22, 18, 22)
        ));

        JLabel cardTitle = new JLabel("Current Guests & Folios");
        cardTitle.setFont(new Font("SansSerif", Font.BOLD, 15));
        cardTitle.setForeground(new Color(30, 30, 30));

        Font itemFont = new Font("SansSerif", Font.PLAIN, 14);
        Color itemColor = new Color(65, 70, 78);

        JLabel guest1 = new JLabel("1. Vikram Mehta \u2014 Deluxe Suite (RM-305, 3 Nights)");
        guest1.setFont(itemFont);
        guest1.setForeground(itemColor);

        JLabel guest2 = new JLabel("2. Neha Kapoor \u2014 Executive Room (RM-208, 2 Nights)");
        guest2.setFont(itemFont);
        guest2.setForeground(itemColor);

        JLabel guest3 = new JLabel("3. Kabir Sen \u2014 Family Suite (Bill: \u20B9 12,600)");
        guest3.setFont(itemFont);
        guest3.setForeground(itemColor);

        cardPanel.add(cardTitle);
        cardPanel.add(Box.createVerticalStrut(16));
        cardPanel.add(guest1);
        cardPanel.add(Box.createVerticalStrut(12));
        cardPanel.add(guest2);
        cardPanel.add(Box.createVerticalStrut(12));
        cardPanel.add(guest3);

        bodyPanel.add(cardPanel, BorderLayout.CENTER);

        // --- Right Section: View Report Button ---
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(Color.WHITE);

        JButton reportButton = new JButton("View Report", createBarChartIcon());
        reportButton.setBackground(buttonBlue);
        reportButton.setForeground(Color.WHITE);
        reportButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        reportButton.setIconTextGap(8);
        reportButton.setFocusPainted(false);
        reportButton.setBorderPainted(false);
        reportButton.setOpaque(true);
        reportButton.setPreferredSize(new Dimension(145, 42));
        reportButton.setMaximumSize(new Dimension(145, 42));
        reportButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Simple action when clicked
        reportButton.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Active Guests: 3\nPending Folio Highlight: Kabir Sen (\u20B9 12,600)",
                "Guest Billing Report",
                JOptionPane.INFORMATION_MESSAGE
        ));

        rightPanel.add(Box.createVerticalGlue());
        rightPanel.add(reportButton);
        rightPanel.add(Box.createVerticalGlue());

        bodyPanel.add(rightPanel, BorderLayout.EAST);

        mainPanel.add(bodyPanel, BorderLayout.CENTER);
        add(mainPanel);
    }

    // Simple custom panel that draws the orange 5-point star
    private static class StarPanel extends JPanel {
        StarPanel() {
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(86, 76));
            setMaximumSize(new Dimension(86, 76));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int cx = 43, cy = 40;
            int outerRadius = 34;
            int innerRadius = 14;
            int[] xPoints = new int[10];
            int[] yPoints = new int[10];

            for (int i = 0; i < 10; i++) {
                double angle = Math.toRadians(-90 + i * 36);
                int r = (i % 2 == 0) ? outerRadius : innerRadius;
                xPoints[i] = (int) Math.round(cx + r * Math.cos(angle));
                yPoints[i] = (int) Math.round(cy + r * Math.sin(angle));
            }

            g2.setColor(new Color(245, 166, 35)); // Orange fill
            g2.fillPolygon(xPoints, yPoints, 10);
            g2.setColor(new Color(200, 120, 0));  // Darker outline
            g2.drawPolygon(xPoints, yPoints, 10);
        }
    }

    // Tiny bar chart icon for the "View Report" button
    private static Icon createBarChartIcon() {
        return new Icon() {
            public int getIconWidth() { return 15; }
            public int getIconHeight() { return 14; }

            public void paintIcon(Component c, Graphics g, int x, int y) {
                g.setColor(Color.WHITE);
                g.fillRect(x, y, 15, 14);
                g.setColor(new Color(220, 60, 50));   // Red bar
                g.fillRect(x + 2, y + 6, 3, 6);
                g.setColor(new Color(40, 165, 80));   // Green bar
                g.fillRect(x + 6, y + 3, 3, 9);
                g.setColor(new Color(30, 100, 210));  // Blue bar
                g.fillRect(x + 10, y + 5, 3, 7);
            }
        };
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CheckedInGuestsBilling().setVisible(true));
    }
}
