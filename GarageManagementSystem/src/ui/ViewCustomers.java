package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

import dao.CustomerDAO;
import model.Customer;

public class ViewCustomers {

    public ViewCustomers() {

        JFrame frame = new JFrame("View Customers");
        frame.setSize(600, 400);

        // Column Names
        String[] columns = {"ID", "Name", "Phone", "Address"};

        // Table Model
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        // JTable
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        frame.add(scrollPane);

        // Fetch Data from DB
        CustomerDAO dao = new CustomerDAO();
        List<Customer> customers = dao.getAllCustomers();

        // Add Data to Table
        for (Customer c : customers) {
            Object[] row = {
                c.getCustomerId(),
                c.getName(),
                c.getPhone(),
                c.getAddress()
            };
            model.addRow(row);
        }

        frame.setVisible(true);
    }
}