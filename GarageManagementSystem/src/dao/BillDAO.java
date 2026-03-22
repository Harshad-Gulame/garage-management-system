package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Bill;
import util.DBConnection;

public class BillDAO {
	public void addBill(Bill b) {
	    try {
	        Connection con = DBConnection.getConnection();

	        String query = "INSERT INTO bills(service_id, total_amount, payment_status) VALUES (?, ?, ?)";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, b.getServiceId());
	        ps.setDouble(2, b.getTotalAmount());
	        ps.setString(3, b.getPaymentStatus());

	        ps.executeUpdate();

	        System.out.println("Bill Generated Successfully");

	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}
	
	public List<Bill> getAllBills() {

	    List<Bill> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();

	        String query = "SELECT * FROM bills";

	        PreparedStatement ps = con.prepareStatement(query);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Bill b = new Bill();

	            b.setBillId(rs.getInt("bill_id"));
	            b.setServiceId(rs.getInt("service_id"));
	            b.setTotalAmount(rs.getDouble("total_amount"));
	            b.setPaymentStatus(rs.getString("payment_status"));

	            list.add(b);
	        }

	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	    }

	    return list;
	}
}
