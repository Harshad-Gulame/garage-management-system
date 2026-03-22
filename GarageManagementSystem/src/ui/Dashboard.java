package ui;

import javax.swing.*;
import java.awt.*;

public class Dashboard {

    public Dashboard() {

        JFrame frame = new JFrame("Garage Management System");

        // Background
        frame.getContentPane().setBackground(new Color(240, 248, 255));

        frame.setSize(700, 500);
        frame.setLayout(null);

        // Title
        JLabel title = new JLabel("Garage Management System");
        title.setBounds(180, 20, 400, 40);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        frame.add(title);

        // Common Font
        Font font = new Font("Arial", Font.BOLD, 14);

        // Button Color
        Color btnColor = new Color(0, 123, 255);

        // ===== LEFT SIDE BUTTONS =====
        JButton btnCustomer = new JButton("Add Customer");
        styleButton(btnCustomer, font, btnColor);
        btnCustomer.setBounds(100, 100, 200, 40);
        frame.add(btnCustomer);

        JButton btnVehicle = new JButton("Add Vehicle");
        styleButton(btnVehicle, font, btnColor);
        btnVehicle.setBounds(100, 160, 200, 40);
        frame.add(btnVehicle);

        JButton btnService = new JButton("Add Service");
        styleButton(btnService, font, btnColor);
        btnService.setBounds(100, 220, 200, 40);
        frame.add(btnService);

        JButton btnBill = new JButton("Generate Bill");
        styleButton(btnBill, font, btnColor);
        btnBill.setBounds(100, 280, 200, 40);
        frame.add(btnBill);

        // ===== RIGHT SIDE BUTTONS =====
        JButton btnViewCustomers = new JButton("View Customers");
        styleButton(btnViewCustomers, font, btnColor);
        btnViewCustomers.setBounds(350, 100, 200, 40);
        frame.add(btnViewCustomers);

        JButton btnViewVehicles = new JButton("View Vehicles");
        styleButton(btnViewVehicles, font, btnColor);
        btnViewVehicles.setBounds(350, 160, 200, 40);
        frame.add(btnViewVehicles);

        JButton btnViewServices = new JButton("View Services");
        styleButton(btnViewServices, font, btnColor);
        btnViewServices.setBounds(350, 220, 200, 40);
        frame.add(btnViewServices);

        JButton btnViewBills = new JButton("View Bills");
        styleButton(btnViewBills, font, btnColor);
        btnViewBills.setBounds(350, 280, 200, 40);
        frame.add(btnViewBills);

        // ===== ACTIONS =====
        btnCustomer.addActionListener(e -> new CustomerForm());
        btnVehicle.addActionListener(e -> new VehicleForm());
        btnService.addActionListener(e -> new ServiceForm());
        btnBill.addActionListener(e -> new BillForm());

        btnViewCustomers.addActionListener(e -> new ViewCustomers());
        btnViewVehicles.addActionListener(e -> new ViewVehicles());
        btnViewServices.addActionListener(e -> new ViewServices());
        btnViewBills.addActionListener(e -> new ViewBills());

        frame.setVisible(true);
    }

    // 🔥 Button Styling Method
    private void styleButton(JButton btn, Font font, Color bgColor) {
        btn.setFont(font);
        btn.setBackground(Color.BLACK);
        btn.setForeground(Color.BLACK); // white text (important)
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
    }
}