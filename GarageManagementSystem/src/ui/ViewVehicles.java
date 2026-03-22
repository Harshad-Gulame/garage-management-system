package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

import dao.VehicleDAO;
import model.Vehicle;

public class ViewVehicles {

    public ViewVehicles() {

        JFrame frame = new JFrame("View Vehicles");
        frame.setSize(600, 400);

        String[] columns = {"Vehicle ID", "Customer ID", "Vehicle No", "Model"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane);

        VehicleDAO dao = new VehicleDAO();
        List<Vehicle> list = dao.getAllVehicles();

        for (Vehicle v : list) {
            Object[] row = {
                v.getVehicleId(),
                v.getCustomerId(),
                v.getVehicleNumber(),
                v.getModel()
            };
            model.addRow(row);
        }

        frame.setVisible(true);
    }
}