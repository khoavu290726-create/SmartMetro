package person;

import java.util.ArrayList;
import java.util.List;

import schedule.Trip;

public class Driver extends Staff {
	// Danh sách các chuyến đi được phân công (Lịch trình)
    private List<Trip> assignedTrips; 

    public Driver(String employeeID, String name, String role, double salary, List<Trip> assignedTrips) {
		super(employeeID, name, role, salary);
		this.assignedTrips = assignedTrips;
	}

	// Phân công chuyến đi cho tài xế
    public void assignTrip(Trip trip) {
        if (trip != null) {
            this.assignedTrips.add(trip);
            // Quan trọng: Cập nhật ngược lại cho Trip biết ai là tài xế
            trip.setDriver(this); 
        }
    }

    @Override
    public void work() {
        System.out.println("Driver " + this.name + " is operating a vehicle.");
        // Logic: Lấy chuyến đi hiện tại đang trạng thái IN_TRANSIT để lái
    }

    public List<Trip> getAssignedTrips() {
        return assignedTrips;
    }
}
