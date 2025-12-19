package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Signup extends JFrame implements ActionListener {

    Choice loginASCho;
    JTextField meterText, employerText, userNameText, nameText;
    JPasswordField passwordText;
    JButton create, back;

    public Signup() {

        super("Create Account");
        setSize(650, 420);
        setLocation(450, 180);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 247, 255));

        // Title
        JLabel heading = new JLabel("Create New Account");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        heading.setBounds(30, 20, 300, 30);
        add(heading);

        // Account Type
        JLabel createAs = new JLabel("Account Type");
        createAs.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        createAs.setBounds(30, 80, 150, 25);
        add(createAs);

        loginASCho = new Choice();
        loginASCho.add("Admin");
        loginASCho.add("Customer");
        loginASCho.setBounds(180, 80, 150, 25);
        add(loginASCho);

        // Meter Number Field
        JLabel meterNo = new JLabel("Meter Number");
        meterNo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        meterNo.setBounds(30, 130, 150, 25);
        add(meterNo);

        meterText = new JTextField();
        meterText.setBounds(180, 130, 150, 25);
        meterText.setVisible(false);
        add(meterText);

        // Employer ID (Only for Admin)
        JLabel employerID = new JLabel("Employer ID");
        employerID.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        employerID.setBounds(30, 130, 150, 25);
        add(employerID);

        employerText = new JTextField();
        employerText.setBounds(180, 130, 150, 25);
        add(employerText);

        // Username
        JLabel userName = new JLabel("Username");
        userName.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userName.setBounds(30, 180, 150, 25);
        add(userName);

        userNameText = new JTextField();
        userNameText.setBounds(180, 180, 150, 25);
        add(userNameText);

        // Name
        JLabel name = new JLabel("Full Name");
        name.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        name.setBounds(30, 230, 150, 25);
        add(name);

        nameText = new JTextField();
        nameText.setBounds(180, 230, 150, 25);
        nameText.setEditable(true);
        add(nameText);

        // Auto-fill name when meter number is typed
        meterText.addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent e) {
                if (meterText.getText().trim().isEmpty()) return;

                try {
                    database db = new database();
                    String sql = "SELECT name FROM new_customer WHERE meter_no = ?";
                    PreparedStatement pst = db.connection.prepareStatement(sql);
                    pst.setString(1, meterText.getText().trim());
                    ResultSet rs = pst.executeQuery();

                    if (rs.next()) {
                        nameText.setText(rs.getString("name"));
                        nameText.setEditable(false);
                    } else {
                        nameText.setEditable(true);
                    }

                    rs.close();
                    pst.close();

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        // Password
        JLabel pass = new JLabel("Password");
        pass.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        pass.setBounds(30, 280, 150, 25);
        add(pass);

        passwordText = new JPasswordField();
        passwordText.setBounds(180, 280, 150, 25);
        add(passwordText);

        // When account type changes
        loginASCho.addItemListener(e -> {
            boolean isCustomer = loginASCho.getSelectedItem().equals("Customer");

            employerID.setVisible(!isCustomer);
            employerText.setVisible(!isCustomer);

            meterNo.setVisible(isCustomer);
            meterText.setVisible(isCustomer);

            nameText.setEditable(isCustomer);
        });

        // Buttons
        create = new JButton("Create");
        create.setFont(new Font("Segoe UI", Font.BOLD, 14));
        create.setBackground(new Color(0, 122, 255));
        create.setForeground(Color.white);
        create.setBounds(70, 330, 120, 30);
        create.addActionListener(this);
        add(create);

        back = new JButton("Back");
        back.setFont(new Font("Segoe UI", Font.BOLD, 14));
        back.setBackground(new Color(200, 200, 200));
        back.setBounds(220, 330, 120, 30);
        back.addActionListener(this);
        add(back);

        // Image
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/boy.png"));
        Image img = icon.getImage().getScaledInstance(260, 260, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(img));
        imgLabel.setBounds(350, 60, 260, 260);
        add(imgLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == back) {
            setVisible(false);
            new Login();
            return;
        }

        String type = loginASCho.getSelectedItem();
        String username = userNameText.getText().trim();
        String fullname = nameText.getText().trim();
        String password = new String(passwordText.getPassword()).trim();
        String meter = meterText.getText().trim();

        if (username.isEmpty() || fullname.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }

        try {
            database db = new database();
            PreparedStatement pst;

            if (type.equals("Admin")) {

                pst = db.connection.prepareStatement(
                        "INSERT INTO Signup (meter_no, username, name, password, usertype) VALUES (?, ?, ?, ?, ?)"
                );
                pst.setString(1, "ADMIN");
                pst.setString(2, username);
                pst.setString(3, fullname);
                pst.setString(4, password);
                pst.setString(5, "Admin");

            } else {

                if (meter.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Enter meter number!");
                    return;
                }

                PreparedStatement check = db.connection.prepareStatement(
                        "SELECT meter_no FROM Signup WHERE meter_no=?"
                );
                check.setString(1, meter);
                ResultSet rs = check.executeQuery();

                if (rs.next()) {

                    pst = db.connection.prepareStatement(
                            "UPDATE Signup SET username=?, password=?, usertype='Customer' WHERE meter_no=?"
                    );
                    pst.setString(1, username);
                    pst.setString(2, password);
                    pst.setString(3, meter);

                } else {

                    pst = db.connection.prepareStatement(
                            "INSERT INTO Signup (meter_no, username, name, password, usertype) VALUES (?, ?, ?, ?, 'Customer')"
                    );
                    pst.setString(1, meter);
                    pst.setString(2, username);
                    pst.setString(3, fullname);
                    pst.setString(4, password);
                }
            }

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Account Created Successfully!");
            setVisible(false);
            new Login();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Signup();
    }
}
