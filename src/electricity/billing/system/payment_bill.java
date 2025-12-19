package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class payment_bill extends JFrame implements ActionListener {

    JButton back;
    String meter, month, amount;

    payment_bill(String meter, String month, String amount) {
        this.meter = meter;
        this.month = month;
        this.amount = amount;

        setTitle("Payment Successful");
        setSize(500, 400);
        setLocation(450, 200);
        setLayout(null);
        getContentPane().setBackground(Color.white);

        JLabel heading = new JLabel("Payment Successful!");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setBounds(120, 20, 400, 40);
        heading.setForeground(new Color(0, 128, 0));
        add(heading);

        JLabel meterLabel = new JLabel("Meter Number: " + meter);
        meterLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        meterLabel.setBounds(50, 100, 300, 30);
        add(meterLabel);

        JLabel monthLabel = new JLabel("Month Paid: " + month);
        monthLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        monthLabel.setBounds(50, 150, 300, 30);
        add(monthLabel);

        JLabel amountLabel = new JLabel("Amount Paid: ₹" + amount);
        amountLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        amountLabel.setBounds(50, 200, 300, 30);
        add(amountLabel);

        back = new JButton("Back");
        back.setBounds(180, 280, 120, 35);
        back.setBackground(new Color(0, 120, 215));
        back.setForeground(Color.white);
        back.setFont(new Font("Segoe UI", Font.BOLD, 16));
        back.addActionListener(this);
        add(back);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new pay_bill(meter);
    }

    public static void main(String[] args) {
        new payment_bill("12345", "November", "950");
    }
}
