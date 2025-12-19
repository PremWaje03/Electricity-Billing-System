package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class main_class extends JFrame implements ActionListener {

    String accountType, meter_no;

    public main_class(String accountType, String meter_no) {

        this.accountType = accountType;
        this.meter_no = meter_no;

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setTitle("Electricity Billing System");

        ImageIcon topImg = new ImageIcon(ClassLoader.getSystemResource("icon/ebs.png"));
        Image img2 = topImg.getImage().getScaledInstance(1530, 830, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(img2));
        add(background);

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        // ---------------- MENU FOR ADMIN ----------------
        if (accountType.equals("Admin")) {

            JMenu menu = new JMenu("Menu");
            menuBar.add(menu);

            menu.add(menuItem("New Customer"));
            menu.add(menuItem("Customer Details"));
            menu.add(menuItem("Deposit Details"));
            menu.add(menuItem("Calculate Bill"));
        }

        // ---------------- MENU FOR CUSTOMER ----------------
        if (accountType.equals("Customer")) {

            JMenu userMenu = new JMenu("User");
            menuBar.add(userMenu);

            userMenu.add(menuItem("Pay Bill"));
            userMenu.add(menuItem("Bill Details"));

            JMenu infoMenu = new JMenu("Information");
            menuBar.add(infoMenu);

            infoMenu.add(menuItem("View Information"));
            infoMenu.add(menuItem("Update Information"));

            JMenu billMenu = new JMenu("Bill");
            menuBar.add(billMenu);
            billMenu.add(menuItem("Generate Bill"));
        }

        // ---------------- UTILITY MENU ----------------
        JMenu utility = new JMenu("Utility");
        menuBar.add(utility);
        utility.add(menuItem("Notepad"));
        utility.add(menuItem("Calculator"));

        // ---------------- EXIT MENU ----------------
        JMenu exit = new JMenu("Exit");
        menuBar.add(exit);
        exit.add(menuItem("Exit"));

        setLayout(new FlowLayout());
        setVisible(true);
    }

    private JMenuItem menuItem(String name) {
        JMenuItem item = new JMenuItem(name);
        item.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        item.addActionListener(this);
        return item;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String cmd = e.getActionCommand();

        switch (cmd) {

            case "New Customer":
                new newCustomer();
                break;

            case "Customer Details":
                new customer_details();
                break;

            case "Deposit Details":
                new deposit_details();
                break;

            case "Calculate Bill":
                new calculate_bill();
                break;

            case "View Information":
                new view_information(meter_no);
                break;

            case "Update Information":
                new update_information(meter_no);
                break;

            case "Pay Bill":
                new pay_bill(meter_no);
                break;

            case "Bill Details":
                new bill_details(meter_no);
                break;

            case "Generate Bill":
                new generate_bill(meter_no);
                break;

            case "Notepad":
                try {
                    Runtime.getRuntime().exec("notepad.exe");
                } catch (Exception ex) { ex.printStackTrace(); }
                break;

            case "Calculator":
                try {
                    Runtime.getRuntime().exec("calc.exe");
                } catch (Exception ex) { ex.printStackTrace(); }
                break;

            case "Exit":
                setVisible(false);
                new Login();
                break;
        }
    }

    public static void main(String[] args) {
        new main_class("Admin", "0000");
    }
}
