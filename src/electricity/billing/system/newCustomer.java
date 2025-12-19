package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class newCustomer extends JFrame implements ActionListener {

    JLabel heading, meterNumLabel, nameLabel, addressLabel, cityLabel, stateLabel, emailLabel, phoneLabel;
    JTextField nameText, addressText, cityText, stateText, emailText, phoneText;
    JLabel meterNumberText;
    JButton next, cancel;

    public newCustomer() {
        super("New Customer");
        setSize(700, 500);
        setLocation(400, 200);
        setLayout(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(252, 186, 3));
        panel.setBounds(0, 0, 700, 500);
        add(panel);

        heading = new JLabel("New Customer");
        heading.setBounds(180, 10, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 22));
        panel.add(heading);

        nameLabel = new JLabel("Customer Name");
        nameLabel.setBounds(50, 80, 150, 25);
        panel.add(nameLabel);

        nameText = new JTextField();
        nameText.setBounds(200, 80, 180, 25);
        panel.add(nameText);

        meterNumLabel = new JLabel("Meter Number");
        meterNumLabel.setBounds(50, 120, 150, 25);
        panel.add(meterNumLabel);

        meterNumberText = new JLabel();
        meterNumberText.setBounds(200, 120, 180, 25);
        panel.add(meterNumberText);

        Random r = new Random();
        long num = Math.abs(r.nextLong() % 1000000);
        meterNumberText.setText(String.valueOf(num));

        addressLabel = new JLabel("Address");
        addressLabel.setBounds(50, 160, 150, 25);
        panel.add(addressLabel);

        addressText = new JTextField();
        addressText.setBounds(200, 160, 180, 25);
        panel.add(addressText);

        cityLabel = new JLabel("City");
        cityLabel.setBounds(50, 200, 150, 25);
        panel.add(cityLabel);

        cityText = new JTextField();
        cityText.setBounds(200, 200, 180, 25);
        panel.add(cityText);

        stateLabel = new JLabel("State");
        stateLabel.setBounds(50, 240, 150, 25);
        panel.add(stateLabel);

        stateText = new JTextField();
        stateText.setBounds(200, 240, 180, 25);
        panel.add(stateText);

        emailLabel = new JLabel("Email");
        emailLabel.setBounds(50, 280, 150, 25);
        panel.add(emailLabel);

        emailText = new JTextField();
        emailText.setBounds(200, 280, 180, 25);
        panel.add(emailText);

        phoneLabel = new JLabel("Phone");
        phoneLabel.setBounds(50, 320, 150, 25);
        panel.add(phoneLabel);

        phoneText = new JTextField();
        phoneText.setBounds(200, 320, 180, 25);
        panel.add(phoneText);

        next = new JButton("Next");
        next.setBounds(120, 390, 100, 28);
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        panel.add(next);

        cancel = new JButton("Cancel");
        cancel.setBounds(240, 390, 100, 28);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        panel.add(cancel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == cancel) {
            setVisible(false);
            return;
        }

        String name = nameText.getText().trim();
        String meter = meterNumberText.getText().trim();
        String address = addressText.getText().trim();
        String city = cityText.getText().trim();
        String state = stateText.getText().trim();
        String email = emailText.getText().trim();
        String phone = phoneText.getText().trim();

        if (name.isEmpty() || address.isEmpty() || city.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill required fields!");
            return;
        }

        try {
            database db = new database();

            // INSERT into customer table
            String sql1 = "INSERT INTO new_customer (name, meter_no, address, city, state, email, phone_no) VALUES (?, ?, ?, ?, ?, ?, ?)";
            var pst1 = db.connection.prepareStatement(sql1);
            pst1.setString(1, name);
            pst1.setString(2, meter);
            pst1.setString(3, address);
            pst1.setString(4, city);
            pst1.setString(5, state);
            pst1.setString(6, email);
            pst1.setString(7, phone);
            pst1.executeUpdate();

            // INSERT into Signup table — CORRECTED
            String sql2 = "INSERT INTO Signup (meter_no, username, name, password, usertype) VALUES (?, NULL, ?, NULL, 'Customer')";
            var pst2 = db.connection.prepareStatement(sql2);
            pst2.setString(1, meter);
            pst2.setString(2, name);
            pst2.executeUpdate();

            JOptionPane.showMessageDialog(this, "Customer Added Successfully!");

            setVisible(false);
            new meterInfo(meter);

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new newCustomer();
    }
}
