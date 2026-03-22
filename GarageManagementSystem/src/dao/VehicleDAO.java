package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Vehicle;
import util.DBConnection;

public class VehicleDAO {

	public void addVehicle(Vehicle v) {
	    try {
	        Connection con = DBConnection.getConnection();

	        String query = "INSERT INTO vehicles(customer_id, vehicle_number, model) VALUES (?, ?, ?)";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, v.getCustomerId());
	        ps.setString(2, v.getVehicleNumber());
	        ps.setString(3, v.getModel());

	        ps.executeUpdate();

	        System.out.println("Vehicle Added Successfully");

	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}
	
	
	public List<Vehicle> getAllVehicles() {

	    List<Vehicle> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();

	        String query = "SELECT * FROM vehicles";

	        PreparedStatement ps = con.prepareStatement(query);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Vehicle v = new Vehicle();

	            v.setVehicleId(rs.getInt("vehicle_id"));
	            v.setCustomerId(rs.getInt("customer_id"));
	            v.setVehicleNumber(rs.getString("vehicle_number"));
	            v.setModel(rs.getString("model"));

	            list.add(v);
	        }

	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	    }

	    return list;
	}
}
