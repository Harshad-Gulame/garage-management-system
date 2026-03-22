package ui;

import javax.swing.*;
import dao.VehicleDAO;
import model.Vehicle;

public class VehicleForm {

    public VehicleForm() {

        JFrame frame = new JFrame("Add Vehicle");
        frame.setSize(400, 300);
        frame.setLayout(null);

        // Labels
        JLabel custLabel = new JLabel("Customer ID:");
        custLabel.setBounds(50, 50, 100, 30);
        frame.add(custLabel);

        JLabel numberLabel = new JLabel("Vehicle No:");
        numberLabel.setBounds(50, 100, 100, 30);
        frame.add(numberLabel);

        JLabel modelLabel = new JLabel("Model:");
        modelLabel.setBounds(50, 150, 100, 30);
        frame.add(modelLabel);

        // Fields
        JTextField custField = new JTextField();
        custField.setBounds(150, 50, 150, 30);
        frame.add(custField);

        JTextField numberField = new JTextField();
        numberField.setBounds(150, 100, 150, 30);
        frame.add(numberField);

        JTextField modelField = new JTextField();
        modelField.setBounds(150, 150, 150, 30);
        frame.add(modelField);

        // Button
        JButton btn = new JButton("Add Vehicle");
        btn.setBounds(120, 200, 150, 30);
        frame.add(btn);

        // Action
        btn.addActionListener(e -> {

            try {
                int customerId = Integer.parseInt(custField.getText());
                String vehicleNo = numberField.getText();
                String model = modelField.getText();

                if (vehicleNo.isEmpty() || model.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Fill all fields!");
                    return;
                }

                Vehicle v = new Vehicle();
                v.setCustomerId(customerId);
                v.setVehicleNumber(vehicleNo);
                v.setModel(model);

                VehicleDAO dao = new VehicleDAO();
                dao.addVehicle(v);

                JOptionPane.showMessageDialog(frame, "Vehicle Added!");

                custField.setText("");
                numberField.setText("");
                modelField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Input!");
            }
        });

        frame.setVisible(true);
    }
}