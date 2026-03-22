package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.ServiceRecord;

import model.Vehicle;
import util.DBConnection;
public class ServiceDAO {

	public void addService(ServiceRecord s) {
	    try {
	        Connection con = DBConnection.getConnection();

	        String query = "INSERT INTO services(vehicle_id, service_type, service_date, cost) VALUES (?, ?, ?, ?)";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, s.getVehicleId());
	        ps.setString(2, s.getServiceType());
	        ps.setDate(3, s.getServiceDate());
	        ps.setDouble(4, s.getCost());

	        ps.executeUpdate();

	        System.out.println("Service Added Successfully");

	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}
	
	public List<ServiceRecord> getAllServices() {

	    List<ServiceRecord> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();

	        String query = "SELECT * FROM services";

	        PreparedStatement ps = con.prepareStatement(query);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            ServiceRecord s = new ServiceRecord();

	            s.setServiceId(rs.getInt("service_id"));
	            s.setVehicleId(rs.getInt("vehicle_id"));
	            s.setServiceType(rs.getString("service_type"));
	            s.setServiceDate(rs.getDate("service_date"));
	            s.setCost(rs.getDouble("cost"));

	            list.add(s);
	        }

	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	    }

	    return list;
	}
}
