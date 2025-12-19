package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class bill_details extends JFrame {

    public bill_details(String meter) {

        setTitle("Bill Details");
        setSize(700, 600);
        setLocation(400, 150);

        JTable table = new JTable();

        try {
            database db = new database();
            PreparedStatement pst = db.connection.prepareStatement(
                    "SELECT * FROM bill WHERE meter_no=?"
            );
            pst.setString(1, meter);
            ResultSet rs = pst.executeQuery();

            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        add(new JScrollPane(table));
        setVisible(true);
    }
}
