package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

import dao.BillDAO;
import model.Bill;

public class ViewBills {

    public ViewBills() {

        JFrame frame = new JFrame("View Bills");
        frame.setSize(600, 400);

        String[] columns = {"Bill ID", "Service ID", "Amount", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane);

        BillDAO dao = new BillDAO();
        List<Bill> list = dao.getAllBills();

        for (Bill b : list) {
            Object[] row = {
                b.getBillId(),
                b.getServiceId(),
                b.getTotalAmount(),
                b.getPaymentStatus()
            };
            model.addRow(row);
        }

        frame.setVisible(true);
    }
}