package electricity.billing.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class customer_details extends JFrame implements ActionListener {

    Choice searchMeterCho, searchNameCho;
    JTable table;
    JButton searchBtn, printBtn, closeBtn;

    public customer_details() {

        super("Customer Details");
        setSize(900, 550);
        setLocation(350, 150);
        setLayout(null);
        getContentPane().setBackground(new Color(192, 186, 254));

        JLabel meterLabel = new JLabel("Search by Meter No");
        meterLabel.setBounds(30, 20, 150, 25);
        meterLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(meterLabel);

        searchMeterCho = new Choice();
        searchMeterCho.setBounds(180, 20, 150, 25);
        add(searchMeterCho);

        JLabel nameLabel = new JLabel("Search by Name");
        nameLabel.setBounds(360, 20, 150, 25);
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(nameLabel);

        searchNameCho = new Choice();
        searchNameCho.setBounds(500, 20, 150, 25);
        add(searchNameCho);

        loadChoices();
        loadFullTable();

        searchBtn = new JButton("Search");
        searchBtn.setBounds(30, 60, 100, 30);
        searchBtn.addActionListener(this);
        add(searchBtn);

        printBtn = new JButton("Print");
        printBtn.setBounds(150, 60, 100, 30);
        printBtn.addActionListener(this);
        add(printBtn);

        closeBtn = new JButton("Close");
        closeBtn.setBounds(700, 60, 100, 30);
        closeBtn.addActionListener(this);
        add(closeBtn);

        table = new JTable();
        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(0, 110, 900, 420);
        add(pane);

        setVisible(true);
    }

    private void loadChoices() {
        try {
            database db = new database();

            PreparedStatement pst = db.connection.prepareStatement("SELECT meter_no, name FROM new_customer");
            ResultSet rs = pst.executeQuery();

            searchMeterCho.removeAll();
            searchNameCho.removeAll();

            while (rs.next()) {
                searchMeterCho.add(rs.getString("meter_no"));

                String name = rs.getString("name");
                boolean exists = false;
                for (int i = 0; i < searchNameCho.getItemCount(); i++) {
                    if (searchNameCho.getItem(i).equals(name)) {
                        exists = true;
                        break;
                    }
                }
                if (!exists) searchNameCho.add(name);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void loadFullTable() {
        try {
            database db = new database();
            ResultSet rs = db.connection.prepareStatement("SELECT * FROM new_customer").executeQuery();

            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();

        if (command.equals("Close")) {
            setVisible(false);
            return;
        }

        if (command.equals("Print")) {
            try {
                table.print();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            return;
        }

        if (command.equals("Search")) {
            String meter = searchMeterCho.getSelectedItem();
            String name = searchNameCho.getSelectedItem();

            String query;

            if (!meter.isEmpty() && !name.isEmpty()) {
                query = "SELECT * FROM new_customer WHERE meter_no=? AND name=?";
            } else if (!meter.isEmpty()) {
                query = "SELECT * FROM new_customer WHERE meter_no=?";
            } else {
                query = "SELECT * FROM new_customer WHERE name=?";
            }

            try {
                database db = new database();
                PreparedStatement pst = db.connection.prepareStatement(query);

                if (query.contains("AND")) {
                    pst.setString(1, meter);
                    pst.setString(2, name);
                } else {
                    pst.setString(1, !meter.isEmpty() ? meter : name);
                }

                ResultSet rs = pst.executeQuery();
                table.setModel(DbUtils.resultSetToTableModel(rs));

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new customer_details();
    }
}
