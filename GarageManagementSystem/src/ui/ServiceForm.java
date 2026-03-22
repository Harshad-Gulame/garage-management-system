package ui;

import javax.swing.*;
import java.sql.Date;

import dao.ServiceDAO;
import model.ServiceRecord;

public class ServiceForm {

    public ServiceForm() {

        JFrame frame = new JFrame("Add Service");
        frame.setSize(400, 350);
        frame.setLayout(null);

        // Labels
        JLabel vehicleLabel = new JLabel("Vehicle ID:");
        vehicleLabel.setBounds(50, 50, 120, 30);
        frame.add(vehicleLabel);

        JLabel typeLabel = new JLabel("Service Type:");
        typeLabel.setBounds(50, 100, 120, 30);
        frame.add(typeLabel);

        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        dateLabel.setBounds(50, 150, 150, 30);
        frame.add(dateLabel);

        JLabel costLabel = new JLabel("Cost:");
        costLabel.setBounds(50, 200, 120, 30);
        frame.add(costLabel);

        // Fields
        JTextField vehicleField = new JTextField();
        vehicleField.setBounds(200, 50, 150, 30);
        frame.add(vehicleField);

        JTextField typeField = new JTextField();
        typeField.setBounds(200, 100, 150, 30);
        frame.add(typeField);

        JTextField dateField = new JTextField();
        dateField.setBounds(200, 150, 150, 30);
        frame.add(dateField);

        JTextField costField = new JTextField();
        costField.setBounds(200, 200, 150, 30);
        frame.add(costField);

        // Button
        JButton btn = new JButton("Add Service");
        btn.setBounds(120, 260, 150, 30);
        frame.add(btn);

        // Action
        btn.addActionListener(e -> {

            try {
                int vehicleId = Integer.parseInt(vehicleField.getText());
                String type = typeField.getText();
                String dateStr = dateField.getText();
                double cost = Double.parseDouble(costField.getText());

                if (type.isEmpty() || dateStr.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Fill all fields!");
                    return;
                }

                ServiceRecord s = new ServiceRecord();
                s.setVehicleId(vehicleId);
                s.setServiceType(type);
                s.setServiceDate(Date.valueOf(dateStr)); // IMPORTANT
                s.setCost(cost);

                ServiceDAO dao = new ServiceDAO();
                dao.addService(s);

                JOptionPane.showMessageDialog(frame, "Service Added!");

                // Clear fields
                vehicleField.setText("");
                typeField.setText("");
                dateField.setText("");
                costField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Input! Use correct format.");
            }
        });

        frame.setVisible(true);
    }
}