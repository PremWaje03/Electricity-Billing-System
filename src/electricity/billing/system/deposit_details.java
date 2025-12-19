package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class deposit_details extends JFrame implements ActionListener {

    Choice meterChoice, monthChoice;
    JTable table;
    JButton searchBtn, printBtn, closeBtn;

    public deposit_details() {

        setTitle("Deposit Details");
        setSize(700, 500);
        setLocation(400, 150);
        setLayout(null);

        JLabel meterLabel = new JLabel("Meter Number:");
        meterLabel.setBounds(30, 20, 120, 25);
        add(meterLabel);

        meterChoice = new Choice();
        meterChoice.setBounds(150, 20, 150, 25);
        add(meterChoice);

        try {
            database db = new database();
            ResultSet rs = db.statement.executeQuery("SELECT meter_no FROM bill");
            while (rs.next()) meterChoice.add(rs.getString("meter_no"));
        } catch (Exception ex) {}

        JLabel monthLabel = new JLabel("Month:");
        monthLabel.setBounds(350, 20, 120, 25);
        add(monthLabel);

        monthChoice = new Choice();
        String[] months = {"January","February","March","April","May","June","July",
                "August","September","October","November","December"};
        for (String m : months) monthChoice.add(m);
        monthChoice.setBounds(420, 20, 150, 25);
        add(monthChoice);

        searchBtn = new JButton("Search");
        searchBtn.setBounds(30, 60, 100, 25);
        searchBtn.addActionListener(this);
        add(searchBtn);

        printBtn = new JButton("Print");
        printBtn.setBounds(150, 60, 100, 25);
        printBtn.addActionListener(this);
        add(printBtn);

        closeBtn = new JButton("Close");
        closeBtn.setBounds(260, 60, 100, 25);
        closeBtn.addActionListener(this);
        add(closeBtn);

        table = new JTable();
        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(0, 110, 700, 350);
        add(pane);

        loadAllBills();
        setVisible(true);
    }

    private void loadAllBills() {
        try {
            database db = new database();
            ResultSet rs = db.statement.executeQuery("SELECT * FROM bill");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == closeBtn) {
            setVisible(false);
            return;
        }

        if (e.getSource() == printBtn) {
            try {
                table.print();
            } catch (Exception ex) {}
            return;
        }

        // search button
        try {
            database db = new database();
            PreparedStatement pst = db.connection.prepareStatement(
                    "SELECT * FROM bill WHERE meter_no=? AND month=?"
            );

            pst.setString(1, meterChoice.getSelectedItem());
            pst.setString(2, monthChoice.getSelectedItem());

            ResultSet rs = pst.executeQuery();
            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
