package schedule;

import java.time.LocalDateTime;

public class MaintenanceLog {
	private String logID;
	private LocalDateTime date;
	private String description;
	private String cost;
	private String status;
	
	public MaintenanceLog(String logID, LocalDateTime date, String description, String cost, String status) {
		super();
		this.logID = logID;
		this.date = date;
		this.description = description;
		this.cost = cost;
		this.status = status;
	}
	public String getLogID() {
		return logID;
	}
	public void setLogID(String logID) {
		this.logID = logID;
	}
	public LocalDateTime getDate() {
		return date;
	}
	public void setDate(LocalDateTime date) {
		this.date = date;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCost() {
		return cost;
	}
	public void setCost(String cost) {
		this.cost = cost;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
}
