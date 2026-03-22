package ui;

import javax.swing.*;
import dao.CustomerDAO;
import model.Customer;

public class CustomerForm {

	public CustomerForm() {

        JFrame frame = new JFrame("Add Customer");
        frame.setSize(400, 350);
        frame.setLayout(null);

        // Labels
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 50, 100, 30);
        frame.add(nameLabel);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(50, 100, 100, 30);
        frame.add(phoneLabel);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(50, 150, 100, 30);
        frame.add(addressLabel);

        // Text Fields
        JTextField nameField = new JTextField();
        nameField.setBounds(150, 50, 150, 30);
        frame.add(nameField);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(150, 100, 150, 30);
        frame.add(phoneField);

        JTextField addressField = new JTextField();
        addressField.setBounds(150, 150, 150, 30);
        frame.add(addressField);

        // Button
        JButton btn = new JButton("Add Customer");
        btn.setBounds(120, 220, 150, 30);
        frame.add(btn);

        // Button Action
        btn.addActionListener(e -> {

            String name = nameField.getText();
            String phone = phoneField.getText();
            String address = addressField.getText();

            // Validation
            if (name.isEmpty() || phone.isEmpty() || address.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill all fields!");
                return;
            }

            // Create Object
            Customer c = new Customer();
            c.setName(name);
            c.setPhone(phone);
            c.setAddress(address);

            // Call DAO
            CustomerDAO dao = new CustomerDAO();
            dao.addCustomer(c);

            // Success Message
            JOptionPane.showMessageDialog(frame, "Customer Added Successfully!");

            // Clear Fields
            nameField.setText("");
            phoneField.setText("");
            addressField.setText("");
        });

        frame.setVisible(true);
    }
}