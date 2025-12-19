package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class calculate_bill extends JFrame implements ActionListener {

    Choice meterChoice, monthChoice;
    JTextField unitText;
    JLabel nameValue, addressValue;
    JButton submitBtn, cancelBtn;

    public calculate_bill() {

        setTitle("Calculate Electricity Bill");
        setSize(700, 450);
        setLocation(400, 200);
        setLayout(null);
        getContentPane().setBackground(new Color(235, 230, 255));

        JLabel heading = new JLabel("Calculate Electricity Bill");
        heading.setBounds(200, 20, 350, 30);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        add(heading);

        JLabel meterLabel = new JLabel("Meter Number:");
        meterLabel.setBounds(50, 90, 150, 25);
        add(meterLabel);

        meterChoice = new Choice();
        meterChoice.setBounds(200, 90, 200, 25);
        add(meterChoice);

        try {
            database db = new database();
            ResultSet rs = db.statement.executeQuery("SELECT meter_no FROM new_customer");

            while (rs.next()) {
                meterChoice.add(rs.getString("meter_no"));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 140, 150, 25);
        add(nameLabel);

        nameValue = new JLabel("");
        nameValue.setBounds(200, 140, 200, 25);
        add(nameValue);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(50, 180, 150, 25);
        add(addressLabel);

        addressValue = new JLabel("");
        addressValue.setBounds(200, 180, 200, 25);
        add(addressValue);

        JLabel unitLabel = new JLabel("Units Consumed:");
        unitLabel.setBounds(50, 220, 150, 25);
        add(unitLabel);

        unitText = new JTextField();
        unitText.setBounds(200, 220, 200, 25);
        add(unitText);

        JLabel monthLabel = new JLabel("Month:");
        monthLabel.setBounds(50, 260, 150, 25);
        add(monthLabel);

        monthChoice = new Choice();
        String[] months = { "January", "February", "March", "April", "May", "June", "July",
                "August", "September", "October", "November", "December" };
        for (String m : months) monthChoice.add(m);

        monthChoice.setBounds(200, 260, 200, 25);
        add(monthChoice);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(120, 330, 120, 35);
        submitBtn.setBackground(new Color(70, 120, 255));
        submitBtn.setForeground(Color.white);
        submitBtn.addActionListener(this);
        add(submitBtn);

        cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(270, 330, 120, 35);
        cancelBtn.setBackground(new Color(70, 120, 255));
        cancelBtn.setForeground(Color.white);
        cancelBtn.addActionListener(this);
        add(cancelBtn);

        meterChoice.addItemListener(e -> loadCustomerInfo());

        loadCustomerInfo();
        setVisible(true);
    }

    private void loadCustomerInfo() {
        try {
            database db = new database();
            PreparedStatement pst = db.connection.prepareStatement(
                    "SELECT name, address FROM new_customer WHERE meter_no=?"
            );
            pst.setString(1, meterChoice.getSelectedItem());

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                nameValue.setText(rs.getString("name"));
                addressValue.setText(rs.getString("address"));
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

        if (e.getSource() == submitBtn) {

            String meter = meterChoice.getSelectedItem();
            String unitsStr = unitText.getText();
            String month = monthChoice.getSelectedItem();

            if (unitsStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter units consumed!");
                return;
            }

            int units = Integer.parseInt(unitsStr);
            int totalBill = 0;

            try {
                database db = new database();
                ResultSet tax = db.statement.executeQuery("SELECT * FROM tax");

                if (tax.next()) {
                    totalBill += units * tax.getInt("cost_per_unit");
                    totalBill += tax.getInt("meter_rent");
                    totalBill += tax.getInt("service_charge");
                    totalBill += tax.getInt("swacch_bharat");
                    totalBill += tax.getInt("fixed_tax");
                }

                PreparedStatement pst = db.connection.prepareStatement(
                        "INSERT INTO bill (meter_no, month, unit, total_bill, status) VALUES (?,?,?,?,?)"
                );

                pst.setString(1, meter);
                pst.setString(2, month);
                pst.setInt(3, units);
                pst.setInt(4, totalBill);
                pst.setString(5, "Not Paid");

                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Bill Calculated Successfully!");
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
