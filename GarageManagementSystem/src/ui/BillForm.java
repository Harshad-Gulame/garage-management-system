package ui;

import javax.swing.*;


import dao.BillDAO;
import model.Bill;

public class BillForm {

    public BillForm() {

        JFrame frame = new JFrame("Generate Bill");
        frame.setSize(400, 300);
        frame.setLayout(null);

        // Labels
        JLabel serviceLabel = new JLabel("Service ID:");
        serviceLabel.setBounds(50, 50, 120, 30);
        frame.add(serviceLabel);

        JLabel amountLabel = new JLabel("Total Amount:");
        amountLabel.setBounds(50, 100, 120, 30);
        frame.add(amountLabel);

        JLabel statusLabel = new JLabel("Payment Status:");
        statusLabel.setBounds(50, 150, 120, 30);
        frame.add(statusLabel);

        // Fields
        JTextField serviceField = new JTextField();
        serviceField.setBounds(180, 50, 150, 30);
        frame.add(serviceField);

        JTextField amountField = new JTextField();
        amountField.setBounds(180, 100, 150, 30);
        frame.add(amountField);

        String[] statusOptions = {"Paid", "Unpaid"};
        JComboBox<String> statusBox = new JComboBox<>(statusOptions);
        statusBox.setBounds(180, 150, 150, 30);
        frame.add(statusBox);

        // Button
        JButton btn = new JButton("Generate Bill");
        btn.setBounds(120, 210, 150, 30);
        frame.add(btn);

        // Action
        btn.addActionListener(e -> {

            try {
                int serviceId = Integer.parseInt(serviceField.getText());
                double amount = Double.parseDouble(amountField.getText());
                String status = (String) statusBox.getSelectedItem();

                Bill b = new Bill();
                b.setServiceId(serviceId);
                b.setTotalAmount(amount);
                b.setPaymentStatus(status);

                BillDAO dao = new BillDAO();
                dao.addBill(b);

                JOptionPane.showMessageDialog(frame, "Bill Generated Successfully!");

                // Clear fields
                serviceField.setText("");
                amountField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Input!");
            }
        });

        frame.setVisible(true);
    }
}