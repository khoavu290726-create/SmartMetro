package person;

public class Customer {
	private String customerID;
	private String name;
	private String phoneNumber;


	public Customer(String customerID, String name, String phoneNumber) {
		super();
		this.customerID = customerID;
		this.name = name;
		this.phoneNumber = phoneNumber;
	}

	public String getCustomerID() {
		return customerID;
	}

	public void setCustomerID(String customerID) {
		this.customerID = customerID;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public void setName(String name) {
		this.name = name;
	}

	// Constructor, getters...
	public String getName() {
		return name;
	}
}
