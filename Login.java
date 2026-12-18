import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    JTextField username;
    JPasswordField password;
    JButton loginButton, clearButton;

    public Login() {

        setTitle("Login Form");
        setSize(650, 350);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(Color.WHITE);

        // Left Panel
        JPanel leftPanel = new JPanel();
        leftPanel.setBounds(15, 15, 240, 280);
        leftPanel.setBackground(new Color(230, 242, 255));
        leftPanel.setLayout(null);
        add(leftPanel);

        JLabel logo = new JLabel("HOTEL", JLabel.CENTER);
        logo.setFont(new Font("Arial", Font.BOLD, 35));
        logo.setForeground(new Color(30, 80, 200));
        logo.setBounds(20, 40, 200, 60);
        leftPanel.add(logo);

        JLabel title = new JLabel(
                "<html><center>Hotel Management<br>System</center></html>",
                JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(10, 110, 220, 60);
        leftPanel.add(title);

        JLabel subtitle = new JLabel(
                "Book - Host - Delight", JLabel.CENTER
        );

        subtitle.setBounds(10, 180, 220, 30);
        leftPanel.add(subtitle);

        // Username
        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(280, 20, 300, 25);
        add(userLabel);

        username = new JTextField();
        username.setBounds(280, 45, 320, 35);
        add(username);

        // Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(280, 85, 300, 25);
        add(passLabel);

        password = new JPasswordField();
        password.setBounds(280, 110, 320, 35);
        add(password);

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setBounds(280, 165, 320, 40);
        loginButton.setBackground(new Color(30, 75, 210));
        loginButton.setForeground(Color.WHITE);
        add(loginButton);

        // Clear Button
        clearButton = new JButton("Clear");
        clearButton.setBounds(280, 215, 320, 40);
        add(clearButton);

        getRootPane().setDefaultButton(loginButton);

        loginButton.addActionListener(e -> {

            String user = username.getText().trim();
            String pass = new String(password.getPassword());

            if (user.equals("reception") && pass.equals("admin")) {

                HotelNavigator.openDashboard();
                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this, "Invalid Username or Password"
                );
            }
        });

        clearButton.addActionListener(e -> {
            username.setText("");
            password.setText("");
            username.requestFocusInWindow();
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Login::new);
    }
}
