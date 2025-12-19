package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;

public class meterInfo extends JFrame implements ActionListener {

    Choice meterLocCho, meterTypCho, phaseCodeCho, billTypeCho;
    JButton submitBtn, cancelBtn;
    String meter_no;

    public meterInfo(String meter_no) {

        this.meter_no = meter_no;

        setTitle("Meter Information");
        setSize(700, 500);
        setLocation(400, 200);
        setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 700, 500);
        panel.setBackground(new Color(240, 235, 250));
        panel.setLayout(null);
        add(panel);

        JLabel heading = new JLabel("Meter Information");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setBounds(220, 20, 300, 30);
        panel.add(heading);

        JLabel meterLabel = new JLabel("Meter Number:");
        meterLabel.setBounds(50, 90, 140, 25);
        meterLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        panel.add(meterLabel);

        JLabel meterValue = new JLabel(meter_no);
        meterValue.setBounds(200, 90, 200, 25);
        meterValue.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        panel.add(meterValue);

        JLabel meterLoc = new JLabel("Meter Location:");
        meterLoc.setBounds(50, 140, 140, 25);
        panel.add(meterLoc);

        meterLocCho = new Choice();
        meterLocCho.add("Inside");
        meterLocCho.add("Outside");
        meterLocCho.setBounds(200, 140, 200, 25);
        panel.add(meterLocCho);

        JLabel meterType = new JLabel("Meter Type:");
        meterType.setBounds(50, 190, 140, 25);
        panel.add(meterType);

        meterTypCho = new Choice();
        meterTypCho.add("Electric Meter");
        meterTypCho.add("Solar Meter");
        meterTypCho.add("Smart Meter");
        meterTypCho.setBounds(200, 190, 200, 25);
        panel.add(meterTypCho);

        JLabel phaseCode = new JLabel("Phase Code:");
        phaseCode.setBounds(50, 240, 140, 25);
        panel.add(phaseCode);

        phaseCodeCho = new Choice();
        phaseCodeCho.add("011");
        phaseCodeCho.add("022");
        phaseCodeCho.add("033");
        phaseCodeCho.add("044");
        phaseCodeCho.add("055");
        phaseCodeCho.add("066");
        phaseCodeCho.add("077");
        phaseCodeCho.add("088");
        phaseCodeCho.add("099");
        phaseCodeCho.setBounds(200, 240, 200, 25);
        panel.add(phaseCodeCho);

        JLabel billType = new JLabel("Bill Type:");
        billType.setBounds(50, 290, 140, 25);
        panel.add(billType);

        billTypeCho = new Choice();
        billTypeCho.add("Normal");
        billTypeCho.add("Industrial");
        billTypeCho.setBounds(200, 290, 200, 25);
        panel.add(billTypeCho);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(150, 360, 120, 35);
        submitBtn.setBackground(new Color(52, 125, 235));
        submitBtn.setForeground(Color.white);
        submitBtn.addActionListener(this);
        panel.add(submitBtn);

        cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(300, 360, 120, 35);
        cancelBtn.setBackground(new Color(52, 125, 235));
        cancelBtn.setForeground(Color.white);
        cancelBtn.addActionListener(this);
        panel.add(cancelBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == cancelBtn) {
            setVisible(false);
            return;
        }

        if (e.getSource() == submitBtn) {

            try {
                database db = new database();
                PreparedStatement pst = db.connection.prepareStatement(
                        "INSERT INTO meter_info (meter_no, meter_location, meter_type, phase_code, bill_type, Days) VALUES (?,?,?,?,?,?)"
                );

                pst.setString(1, meter_no);
                pst.setString(2, meterLocCho.getSelectedItem());
                pst.setString(3, meterTypCho.getSelectedItem());
                pst.setString(4, phaseCodeCho.getSelectedItem());
                pst.setString(5, billTypeCho.getSelectedItem());
                pst.setInt(6, 30);

                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Meter Information Added Successfully");
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
