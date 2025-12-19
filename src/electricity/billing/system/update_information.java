package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class update_information extends JFrame implements ActionListener {

    JTextField addressText, cityText, stateText, emailText, phoneText;
    JLabel nameValue, meterValue;
    JButton updateBtn, cancelBtn;
    String meter;

    public update_information(String meter) {

        this.meter = meter;

        setTitle("Update Customer Information");
        setBounds(380, 150, 850, 550);
        setLayout(null);
        getContentPane().setBackground(new Color(229, 255, 227));

        JLabel heading = new JLabel("Update Customer Information");
        heading.setBounds(50, 20, 400, 30);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        add(heading);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 80, 120, 25);
        add(nameLabel);

        nameValue = new JLabel();
        nameValue.setBounds(180, 80, 200, 25);
        add(nameValue);

        JLabel meterLabel = new JLabel("Meter No:");
        meterLabel.setBounds(50, 120, 120, 25);
        add(meterLabel);

        meterValue = new JLabel(meter);
        meterValue.setBounds(180, 120, 200, 25);
        add(meterValue);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(50, 160, 120, 25);
        add(addressLabel);

        addressText = new JTextField();
        addressText.setBounds(180, 160, 200, 25);
        add(addressText);

        JLabel cityLabel = new JLabel("City:");
        cityLabel.setBounds(50, 200, 120, 25);
        add(cityLabel);

        cityText = new JTextField();
        cityText.setBounds(180, 200, 200, 25);
        add(cityText);

        JLabel stateLabel = new JLabel("State:");
        stateLabel.setBounds(50, 240, 120, 25);
        add(stateLabel);

        stateText = new JTextField();
        stateText.setBounds(180, 240, 200, 25);
        add(stateText);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 280, 120, 25);
        add(emailLabel);

        emailText = new JTextField();
        emailText.setBounds(180, 280, 200, 25);
        add(emailText);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(50, 320, 120, 25);
        add(phoneLabel);

        phoneText = new JTextField();
        phoneText.setBounds(180, 320, 200, 25);
        add(phoneText);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(50, 380, 120, 30);
        updateBtn.setBackground(new Color(33, 106, 145));
        updateBtn.setForeground(Color.white);
        updateBtn.addActionListener(this);
        add(updateBtn);

        cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(200, 380, 120, 30);
        cancelBtn.setBackground(new Color(33, 106, 145));
        cancelBtn.setForeground(Color.white);
        cancelBtn.addActionListener(this);
        add(cancelBtn);

        // IMAGE
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/update.png"));
        Image scaled = img.getImage().getScaledInstance(450, 450, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(scaled));
        imgLabel.setBounds(420, 50, 400, 450);
        add(imgLabel);

        loadExistingDetails();
        setVisible(true);
    }

    private void loadExistingDetails() {
        try {
            database db = new database();
            PreparedStatement pst = db.connection.prepareStatement(
                    "SELECT * FROM new_customer WHERE meter_no=?"
            );
            pst.setString(1, meter);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                nameValue.setText(rs.getString("name"));
                addressText.setText(rs.getString("address"));
                cityText.setText(rs.getString("city"));
                stateText.setText(rs.getString("state"));
                emailText.setText(rs.getString("email"));
                phoneText.setText(rs.getString("phone_no"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == cancelBtn) {
            setVisible(false);
            return;
        }

        if (e.getSource() == updateBtn) {

            try {
                database db = new database();
                PreparedStatement pst = db.connection.prepareStatement(
                        "UPDATE new_customer SET address=?, city=?, state=?, email=?, phone_no=? WHERE meter_no=?"
                );

                pst.setString(1, addressText.getText());
                pst.setString(2, cityText.getText());
                pst.setString(3, stateText.getText());
                pst.setString(4, emailText.getText());
                pst.setString(5, phoneText.getText());
                pst.setString(6, meter);

                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Customer Information Updated Successfully!");
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new update_information("12345");
    }
}
