package model;

public class Customer {
	private int customerId ;
	private String name;
	private String phone;
	private String address;
	
	public Customer() {
		super();
	}
	
	public Customer(int customerId, String name, String phone, String address) {
		this.customerId = customerId ;
		this.name = name ;
		this.phone = phone ;
		this.address = address;
	}
	
	public String getName() {
		return name ;
	}
	public void setName(String name) {
		this.name = name ;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	
	
	@Override
	public String toString() {
		return "Customer{" +
	            "customerId=" + customerId +
	            ", name='" + name + '\'' +
	            ", phone='" + phone + '\'' +
	            ", address='" + address + '\'' +
	            '}';
	}
}
