package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class generate_bill extends JFrame implements ActionListener {

    JTextArea area;
    Choice monthChoice;
    String meter;

    public generate_bill(String meter) {

        this.meter = meter;
        setTitle("Generate Bill");
        setSize(600, 700);
        setLocation(450, 50);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.setLayout(new FlowLayout());
        top.setBackground(new Color(235, 230, 255));

        JLabel heading = new JLabel("Generate Bill");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        top.add(heading);

        JLabel meterLabel = new JLabel(" | Meter: " + meter);
        top.add(meterLabel);

        monthChoice = new Choice();
        String[] months = { "January", "February", "March", "April", "May", "June", "July",
                "August", "September", "October", "November", "December" };
        for (String m : months) monthChoice.add(m);

        top.add(monthChoice);
        add(top, BorderLayout.NORTH);

        area = new JTextArea(40, 20);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        area.setEditable(false);
        add(new JScrollPane(area), BorderLayout.CENTER);

        JButton generate = new JButton("Generate Bill");
        generate.setFont(new Font("Segoe UI", Font.BOLD, 14));
        generate.addActionListener(this);
        add(generate, BorderLayout.SOUTH);

        area.setText("\n\n\tClick 'Generate Bill' to load details...");
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String month = monthChoice.getSelectedItem();

        try {
            database db = new database();

            area.setText("\tPower Limited Electricity Bill\n");
            area.append("\tBill for Month: " + month + "\n");
            area.append("---------------------------------------------------------------\n");

            // Customer Info
            PreparedStatement pst1 = db.connection.prepareStatement(
                    "SELECT * FROM new_customer WHERE meter_no=?"
            );
            pst1.setString(1, meter);
            ResultSet rs1 = pst1.executeQuery();

            if (rs1.next()) {
                area.append("Customer Name : " + rs1.getString("name") + "\n");
                area.append("Meter Number  : " + rs1.getString("meter_no") + "\n");
                area.append("Address       : " + rs1.getString("address") + "\n");
                area.append("City          : " + rs1.getString("city") + "\n");
                area.append("State         : " + rs1.getString("state") + "\n");
                area.append("Email         : " + rs1.getString("email") + "\n");
                area.append("Phone No      : " + rs1.getString("phone_no") + "\n");
            }

            // Meter Info
            PreparedStatement pst2 = db.connection.prepareStatement(
                    "SELECT * FROM meter_info WHERE meter_no=?"
            );
            pst2.setString(1, meter);
            ResultSet rs2 = pst2.executeQuery();

            if (rs2.next()) {
                area.append("\nMeter Location : " + rs2.getString("meter_location"));
                area.append("\nMeter Type     : " + rs2.getString("meter_type"));
                area.append("\nPhase Code     : " + rs2.getString("phase_code"));
                area.append("\nBill Type      : " + rs2.getString("bill_type"));
            }

            // Bill Info
            PreparedStatement pst3 = db.connection.prepareStatement(
                    "SELECT * FROM bill WHERE meter_no=? AND month=?"
            );
            pst3.setString(1, meter);
            pst3.setString(2, month);
            ResultSet rs3 = pst3.executeQuery();

            if (rs3.next()) {
                area.append("\n\nUnits Consumed : " + rs3.getString("unit"));
                area.append("\nTotal Charges  : Rs. " + rs3.getString("total_bill"));
                area.append("\nStatus         : " + rs3.getString("status"));
            } else {
                area.append("\n\nNo bill found for this month.");
            }

            area.append("\n---------------------------------------------------------------");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new generate_bill("12345");
    }
}
