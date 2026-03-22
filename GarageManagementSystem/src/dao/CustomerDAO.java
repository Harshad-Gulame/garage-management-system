package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Customer;
import util.DBConnection;
public class CustomerDAO {

	public void addCustomer(Customer c) {
	    try {
	        Connection con = DBConnection.getConnection();

	        String query = "INSERT INTO customers(name, phone, address) VALUES (?, ?, ?)";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, c.getName());
	        ps.setString(2, c.getPhone());
	        ps.setString(3, c.getAddress());

	        ps.executeUpdate();

	        System.out.println("Customer Added Successfully");

	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}
	
	public List<Customer> getAllCustomers() {

	    List<Customer> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();

	        String query = "SELECT * FROM customers";

	        PreparedStatement ps = con.prepareStatement(query);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Customer c = new Customer();

	            c.setCustomerId(rs.getInt("customer_id"));
	            c.setName((String) rs.getString("name"));
	            c.setPhone((String) rs.getString("phone"));
	            c.setAddress((String) rs.getString("address"));

	            list.add(c);
	        }

	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	    }

	    return list;
	}
}
