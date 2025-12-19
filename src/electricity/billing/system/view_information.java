package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class view_information extends JFrame implements ActionListener {

    String meter;
    JButton cancelBtn;

    public view_information(String meter) {

        this.meter = meter;

        setTitle("View Customer Information");
        setBounds(350, 150, 900, 600);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Customer Information");
        heading.setBounds(250, 20, 400, 30);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(heading);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(40, 100, 120, 25);
        add(nameLabel);

        JLabel nameValue = new JLabel();
        nameValue.setBounds(180, 100, 200, 25);
        add(nameValue);

        JLabel meterLabel = new JLabel("Meter No:");
        meterLabel.setBounds(40, 150, 120, 25);
        add(meterLabel);

        JLabel meterValue = new JLabel();
        meterValue.setBounds(180, 150, 200, 25);
        add(meterValue);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(40, 200, 120, 25);
        add(addressLabel);

        JLabel addressValue = new JLabel();
        addressValue.setBounds(180, 200, 200, 25);
        add(addressValue);

        JLabel cityLabel = new JLabel("City:");
        cityLabel.setBounds(40, 250, 120, 25);
        add(cityLabel);

        JLabel cityValue = new JLabel();
        cityValue.setBounds(180, 250, 200, 25);
        add(cityValue);

        JLabel stateLabel = new JLabel("State:");
        stateLabel.setBounds(40, 300, 120, 25);
        add(stateLabel);

        JLabel stateValue = new JLabel();
        stateValue.setBounds(180, 300, 200, 25);
        add(stateValue);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(40, 350, 120, 25);
        add(emailLabel);

        JLabel emailValue = new JLabel();
        emailValue.setBounds(180, 350, 250, 25);
        add(emailValue);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(40, 400, 120, 25);
        add(phoneLabel);

        JLabel phoneValue = new JLabel();
        phoneValue.setBounds(180, 400, 200, 25);
        add(phoneValue);

        cancelBtn = new JButton("Close");
        cancelBtn.setBounds(150, 460, 120, 30);
        cancelBtn.setBackground(new Color(24, 118, 242));
        cancelBtn.setForeground(Color.white);
        cancelBtn.addActionListener(this);
        add(cancelBtn);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/viewInfo.png"));
        Image scaled = img.getImage().getScaledInstance(500, 350, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(scaled));
        imgLabel.setBounds(400, 150, 450, 350);
        add(imgLabel);

        loadCustomerInfo(nameValue, meterValue, addressValue, cityValue, stateValue, emailValue, phoneValue);

        setVisible(true);
    }

    private void loadCustomerInfo(
            JLabel name, JLabel meterNo, JLabel address,
            JLabel city, JLabel state, JLabel email, JLabel phone
    ) {
        try {
            database db = new database();
            PreparedStatement pst = db.connection.prepareStatement(
                    "SELECT * FROM new_customer WHERE meter_no=?"
            );
            pst.setString(1, meter);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                name.setText(rs.getString("name"));
                meterNo.setText(rs.getString("meter_no"));
                address.setText(rs.getString("address"));
                city.setText(rs.getString("city"));
                state.setText(rs.getString("state"));
                email.setText(rs.getString("email"));
                phone.setText(rs.getString("phone_no"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new view_information("12345");
    }
}
