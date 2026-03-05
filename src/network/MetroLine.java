package network;

import java.util.LinkedList;
import java.util.List;

public class MetroLine {
	private String lineID;
	private String lineName;
	private String color;
	private LinkedList<Station> stations;

	

	public MetroLine(String lineID, String lineName, String color, LinkedList<Station> stations) {
		super();
		this.lineID = lineID;
		this.lineName = lineName;
		this.color = color;
		this.stations = stations;
	}

	public void addStation(Station s) {
		stations.add(s);
	}

	public List<Station> getStations() {
		return stations;
	}

	// Tính khoảng cách giữa 2 trạm bất kỳ trên tuyến này
	// Logic: Cộng dồn khoảng cách các trạm nằm giữa start và end
	public double getDistance(Station start, Station end) {
		int startIndex = stations.indexOf(start);
		int endIndex = stations.indexOf(end);

		if (startIndex == -1 || endIndex == -1)
			return -1; // Không thuộc tuyến này

		double totalDistance = 0;
		int from = Math.min(startIndex, endIndex);
		int to = Math.max(startIndex, endIndex);

		for (int i = from; i < to; i++) {
			totalDistance += stations.get(i).distanceTo(stations.get(i + 1));
		}
		return totalDistance;
	}
	
}
