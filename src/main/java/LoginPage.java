import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage extends JFrame implements ActionListener {

    JLabel title, userLabel, passLabel, statusLabel;
    JTextField userField;
    JPasswordField passField;
    JButton loginButton, resetButton;
    JCheckBox showPassword;

    int attempts = 3;

    public LoginPage() {

        setTitle("Advanced Login Page");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Background Color
        getContentPane().setBackground(new Color(30, 39, 46));

        // Title
        title = new JLabel("LOGIN SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(0, 255, 255));
        title.setBounds(120, 20, 250, 30);

        // Username Label
        userLabel = new JLabel("Username:");
        userLabel.setForeground(Color.WHITE);
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userLabel.setBounds(50, 80, 100, 25);

        userField = new JTextField();
        userField.setBounds(150, 80, 200, 30);
        userField.setBackground(Color.WHITE);
        userField.setForeground(Color.BLACK);

        // Password Label
        passLabel = new JLabel("Password:");
        passLabel.setForeground(Color.WHITE);
        passLabel.setFont(new Font("Arial", Font.BOLD, 14));
        passLabel.setBounds(50, 130, 100, 25);

        passField = new JPasswordField();
        passField.setBounds(150, 130, 200, 30);
        passField.setBackground(Color.WHITE);
        passField.setForeground(Color.BLACK);

        // Checkbox
        showPassword = new JCheckBox("Show Password");
        showPassword.setBounds(150, 170, 150, 25);
        showPassword.setBackground(new Color(30, 39, 46));
        showPassword.setForeground(Color.YELLOW);

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setBounds(80, 220, 120, 35);
        loginButton.setBackground(new Color(46, 204, 113)); // Green
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));

        // Reset Button
        resetButton = new JButton("Reset");
        resetButton.setBounds(230, 220, 120, 35);
        resetButton.setBackground(new Color(231, 76, 60)); // Red
        resetButton.setForeground(Color.WHITE);
        resetButton.setFont(new Font("Arial", Font.BOLD, 14));

        // Status Label
        statusLabel = new JLabel("Attempts Left: 3");
        statusLabel.setBounds(145, 275, 180, 25);
        statusLabel.setForeground(Color.ORANGE);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));

        loginButton.addActionListener(this);
        resetButton.addActionListener(this);

        showPassword.addActionListener(e -> {
            if (showPassword.isSelected())
                passField.setEchoChar((char) 0);
            else
                passField.setEchoChar('*');
        });

        add(title);
        add(userLabel);
        add(userField);
        add(passLabel);
        add(passField);
        add(showPassword);
        add(loginButton);
        add(resetButton);
        add(statusLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == loginButton) {

            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (username.equals("Admin") && password.equals("12345")) {

                JOptionPane.showMessageDialog(this,
                        "Welcome " + username + "!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                loginButton.setEnabled(false);

            } else {

                attempts--;

                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);

                statusLabel.setText("Attempts Left: " + attempts);

                if (attempts == 0) {
                    JOptionPane.showMessageDialog(this,
                            "Account Locked!",
                            "Blocked",
                            JOptionPane.WARNING_MESSAGE);

                    loginButton.setEnabled(false);
                }
            }
        }

        if (e.getSource() == resetButton) {
            userField.setText("");
            passField.setText("");
            showPassword.setSelected(false);
            passField.setEchoChar('*');
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}