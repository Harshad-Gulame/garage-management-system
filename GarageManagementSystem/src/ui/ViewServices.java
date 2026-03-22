package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

import dao.ServiceDAO;
import model.ServiceRecord;

public class ViewServices {

    public ViewServices() {

        JFrame frame = new JFrame("View Services");
        frame.setSize(700, 400);

        String[] columns = {"Service ID", "Vehicle ID", "Type", "Date", "Cost"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane);

        ServiceDAO dao = new ServiceDAO();
        List<ServiceRecord> list = dao.getAllServices();

        for (ServiceRecord s : list) {
            Object[] row = {
                s.getServiceId(),
                s.getVehicleId(),
                s.getServiceType(),
                s.getServiceDate(),
                s.getCost()
            };
            model.addRow(row);
        }

        frame.setVisible(true);
    }
}