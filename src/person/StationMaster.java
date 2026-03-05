package person;

import network.Station;

public class StationMaster extends Staff {
	private Station assignedStation; // Liên kết với Station

   
    public StationMaster(String employeeID, String name, String role, double salary, Station assignedStation) {
		super(employeeID, name, role, salary);
		this.assignedStation = assignedStation;
	}

	// Gán trạm cho trưởng ga quản lý
    public void assignStation(Station station) {
        this.assignedStation = station;
        System.out.println(this.name + " is now managing station: " + station.getName());
    }

    @Override
    public void work() {
        if (assignedStation != null) {
            System.out.println(this.name + " is supervising " + assignedStation.getName());
            // Logic kiểm tra trạm: 
            // checkPassengerFlow();
            // checkFacilities();
        } else {
            System.out.println(this.name + " is currently not assigned to any station.");
        }
    }
    
    public Station getAssignedStation() {
        return assignedStation;
    }

}
