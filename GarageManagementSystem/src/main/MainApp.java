package main;

import java.util.List;

import dao.BillDAO;
import model.Bill;

import java.util.Scanner;

import dao.CustomerDAO;
import model.Customer;

import dao.VehicleDAO;
import model.Vehicle;

import dao.ServiceDAO;
import model.ServiceRecord;
import java.sql.Date;

public class MainApp {
	
	

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CustomerDAO dao = new CustomerDAO();
        VehicleDAO vehicleDAO = new VehicleDAO();
        ServiceDAO serviceDAO = new ServiceDAO();
        BillDAO billDAO = new BillDAO();
        while (true) {
        	System.out.println("\n--- Garage Management System ---");
        	System.out.println("1. Add Customer");
        	System.out.println("2. View Customers");
        	System.out.println("3. Add Vehicle");
        	System.out.println("4. View Vehicles");
        	System.out.println("5. Add Service");
        	System.out.println("6. View Services");
        	System.out.println("7. Generate Bill");
        	System.out.println("8. View Bills");
        	System.out.println("9. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Customer c = new Customer();

                    System.out.print("Enter Name: ");
                    c.setName(sc.next());

                    System.out.print("Enter Phone: ");
                    c.setPhone(sc.next());

                    System.out.print("Enter Address: ");
                    c.setAddress(sc.next());

                    dao.addCustomer(c);
                    break;

                case 2:
                    List<Customer> list = dao.getAllCustomers();

                    for (Customer cust : list) {
                        System.out.println(cust);
                    }
                    break;

                case 3:
                    Vehicle v = new Vehicle();

                    System.out.print("Enter Customer ID: ");
                    v.setCustomerId(sc.nextInt());

                    System.out.print("Enter Vehicle Number: ");
                    v.setVehicleNumber(sc.next());

                    System.out.print("Enter Model: ");
                    v.setModel(sc.next());

                    vehicleDAO.addVehicle(v);
                    break;
                    
                case 4:
                    List<Vehicle> vehicles = vehicleDAO.getAllVehicles();

                    for (Vehicle ve : vehicles) {
                        System.out.println(ve);
                    }
                    break;
                    
                case 5:
                    ServiceRecord s = new ServiceRecord();

                    System.out.print("Enter Vehicle ID: ");
                    s.setVehicleId(sc.nextInt());

                    sc.nextLine(); // clear buffer

                    System.out.print("Enter Service Type: ");
                    s.setServiceType(sc.nextLine());

                    System.out.print("Enter Service Date (YYYY-MM-DD): ");
                    String dateInput = sc.nextLine();
                    s.setServiceDate(Date.valueOf(dateInput));

                    System.out.print("Enter Cost: ");
                    s.setCost(sc.nextDouble());

                    serviceDAO.addService(s);
                    break;
                    
                case 6:
                    List<ServiceRecord> services = serviceDAO.getAllServices();

                    for (ServiceRecord sr : services) {
                        System.out.println(sr);
                    }
                    break;
                    
                case 7:
                    Bill b = new Bill();

                    System.out.print("Enter Service ID: ");
                    b.setServiceId(sc.nextInt());

                    System.out.print("Enter Total Amount: ");
                    b.setTotalAmount(sc.nextDouble());

                    sc.nextLine();

                    System.out.print("Enter Payment Status (Paid/Unpaid): ");
                    b.setPaymentStatus(sc.nextLine());

                    billDAO.addBill(b);
                    break;
                    
                case 8:
                    List<Bill> bills = billDAO.getAllBills();

                    for (Bill bill : bills) {
                        System.out.println(bill);
                    }
                    break;
                    
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}