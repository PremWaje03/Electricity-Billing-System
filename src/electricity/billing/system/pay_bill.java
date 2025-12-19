package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class pay_bill extends JFrame implements ActionListener {

    Choice monthChoice;
    String meter;
    JLabel unitText, totalText, statusText;
    JButton payBtn, backBtn;

    public pay_bill(String meter) {

        this.meter = meter;

        setSize(900, 550);
        setLocation(300, 150);
        setLayout(null);

        JLabel heading = new JLabel("Pay Electricity Bill");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setBounds(120, 5, 400, 30);
        add(heading);

        JLabel meterLabel = new JLabel("Meter Number");
        meterLabel.setBounds(40, 80, 150, 25);
        add(meterLabel);

        JLabel meterValue = new JLabel(meter);
        meterValue.setBounds(250, 80, 200, 25);
        meterValue.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(meterValue);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(40, 130, 150, 25);
        add(nameLabel);

        JLabel nameValue = new JLabel("");
        nameValue.setBounds(250, 130, 200, 25);
        add(nameValue);

        try {
            database db = new database();

            PreparedStatement pst = db.connection.prepareStatement(
                    "SELECT name FROM new_customer WHERE meter_no=?"
            );
            pst.setString(1, meter);
            ResultSet rs = pst.executeQuery();

            if (rs.next())
                nameValue.setText(rs.getString("name"));

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        JLabel monthLabel = new JLabel("Month");
        monthLabel.setBounds(40, 180, 150, 25);
        add(monthLabel);

        monthChoice = new Choice();
        for (String m : new String[]{"January","February","March","April","May","June","July",
                                     "August","September","October","November","December"}) {
            monthChoice.add(m);
        }
        monthChoice.setBounds(250, 180, 150, 25);
        add(monthChoice);

        JLabel unitLabel = new JLabel("Units");
        unitLabel.setBounds(40, 230, 150, 25);
        add(unitLabel);

        unitText = new JLabel("");
        unitText.setBounds(250, 230, 200, 25);
        add(unitText);

        JLabel totalLabel = new JLabel("Total Bill");
        totalLabel.setBounds(40, 280, 150, 25);
        add(totalLabel);

        totalText = new JLabel("");
        totalText.setBounds(250, 280, 200, 25);
        add(totalText);

        JLabel statusLabel = new JLabel("Status");
        statusLabel.setBounds(40, 330, 150, 25);
        add(statusLabel);

        statusText = new JLabel("");
        statusText.setBounds(250, 330, 200, 25);
        statusText.setForeground(Color.RED);
        add(statusText);

        monthChoice.addItemListener(i -> loadBillDetails());

        loadBillDetails();

        payBtn = new JButton("Pay");
        payBtn.setBounds(100, 420, 100, 30);
        payBtn.setBackground(Color.black);
        payBtn.setForeground(Color.white);
        payBtn.addActionListener(this);
        add(payBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(230, 420, 100, 30);
        backBtn.setBackground(Color.black);
        backBtn.setForeground(Color.white);
        backBtn.addActionListener(this);
        add(backBtn);

        setVisible(true);
    }

    private void loadBillDetails() {
        try {
            database db = new database();

            PreparedStatement pst = db.connection.prepareStatement(
                    "SELECT * FROM bill WHERE meter_no=? AND month=?"
            );
            pst.setString(1, meter);
            pst.setString(2, monthChoice.getSelectedItem());

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                unitText.setText(rs.getString("unit"));
                totalText.setText(rs.getString("total_bill"));
                statusText.setText(rs.getString("status"));
            } else {
                unitText.setText("-");
                totalText.setText("-");
                statusText.setText("-");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == backBtn) {
            setVisible(false);
            return;
        }

        if (e.getSource() == payBtn) {
            try {
                database db = new database();

                PreparedStatement pst = db.connection.prepareStatement(
                        "UPDATE bill SET status='Paid' WHERE meter_no=? AND month=?"
                );
                pst.setString(1, meter);
                pst.setString(2, monthChoice.getSelectedItem());

                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Payment Successful!");

                setVisible(false);
                new payment_bill(meter, monthChoice.getSelectedItem(), totalText.getText());


            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new pay_bill("12345");
    }
}
