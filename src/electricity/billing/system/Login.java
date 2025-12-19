package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JTextField userText;
    JPasswordField passwordText;
    Choice loginChoice;
    JButton loginButton, cancelButton, signupButton;

    public Login() {
        super("Login");
        setSize(700, 350);
        setLocation(420, 200);
        setLayout(null);
        getContentPane().setBackground(Color.white);

        // Heading
        JLabel heading = new JLabel("Electricity Billing System");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        heading.setBounds(200, 10, 400, 40);
        add(heading);

        // Username Label
        JLabel username = new JLabel("Username");
        username.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        username.setBounds(300, 70, 100, 20);
        add(username);

        // Username Field
        userText = new JTextField();
        userText.setBounds(400, 70, 180, 25);
        add(userText);

        // Password Label
        JLabel password = new JLabel("Password");
        password.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        password.setBounds(300, 110, 100, 20);
        add(password);

        // Password Field
        passwordText = new JPasswordField();
        passwordText.setBounds(400, 110, 180, 25);
        add(passwordText);

        // Login As Label
        JLabel loggin = new JLabel("Login As");
        loggin.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loggin.setBounds(300, 150, 100, 20);
        add(loggin);

        // Choice Box
        loginChoice = new Choice();
        loginChoice.add("Admin");
        loginChoice.add("Customer");
        loginChoice.setBounds(400, 150, 180, 25);
        add(loginChoice);

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginButton.setBackground(new Color(0, 122, 255));
        loginButton.setForeground(Color.white);
        loginButton.setBounds(300, 200, 100, 30);
        loginButton.addActionListener(this);
        add(loginButton);

        // Cancel Button
        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelButton.setBackground(Color.gray);
        cancelButton.setForeground(Color.white);
        cancelButton.setBounds(420, 200, 100, 30);
        cancelButton.addActionListener(this);
        add(cancelButton);

        // Signup Button
        signupButton = new JButton("Signup");
        signupButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        signupButton.setBackground(new Color(50, 180, 90));
        signupButton.setForeground(Color.white);
        signupButton.setBounds(540, 200, 100, 30);
        signupButton.addActionListener(this);
        add(signupButton);

        // Left Image
        ImageIcon profileImg = new ImageIcon(ClassLoader.getSystemResource("icon/profile.png"));
        Image scaledImg = profileImg.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        JLabel profileLabel = new JLabel(new ImageIcon(scaledImg));
        profileLabel.setBounds(20, 40, 250, 250);
        add(profileLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == cancelButton) {
            System.exit(0);
        }

        if (e.getSource() == signupButton) {
            setVisible(false);
            new Signup();
            return;
        }

        if (e.getSource() == loginButton) {

            String username = userText.getText().trim();
            String password = new String(passwordText.getPassword()).trim();
            String usertype = loginChoice.getSelectedItem();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter username and password!");
                return;
            }

            try {
                database db = new database();

                String sql;
                PreparedStatement pst;

                // Admin Login
                if (usertype.equals("Admin")) {
                    sql = "SELECT * FROM Signup WHERE username=? AND password=? AND usertype='Admin'";
                    pst = db.connection.prepareStatement(sql);
                    pst.setString(1, username);
                    pst.setString(2, password);
                }
                // Customer Login
                else {
                    sql = "SELECT * FROM Signup WHERE username=? AND password=? AND usertype='Customer'";
                    pst = db.connection.prepareStatement(sql);
                    pst.setString(1, username);
                    pst.setString(2, password);
                }

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    String meter = rs.getString("meter_no");

                    JOptionPane.showMessageDialog(this, "Login Successful!");

                    setVisible(false);
                    new main_class(usertype, meter);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Login!");
                }

                database.closeQuietly(rs);
                database.closeQuietly(pst);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }

        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
