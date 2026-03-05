package person;

public abstract class Staff {
	protected String employeeID;
	protected String name;
	protected String role;
	protected double salary;

	public Staff(String employeeID, String name, String role, double salary) {
		this.employeeID = employeeID;
		this.name = name;
		this.role = role;
		this.salary = salary;
	}

	// Method trừu tượng mô tả công việc (Optional - để tăng tính đa hình)
	public abstract void work();

	public String getEmployeeID() {
		return employeeID;
	}

	public String getName() {
		return name;
	}

}
