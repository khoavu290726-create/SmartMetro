package network;

import java.awt.Point;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

import person.Customer;
import person.StationMaster;
import schedule.Gate;

public class Station {
	private String id;
	private String name;
	private Map<BusStop, Double> nearbyBusStops; // Double là distance
	private Point geoCoordinates; // Giả sử có class Point
	private Queue<Customer> passengerQueue;
	private double kmFromHub;
	private boolean isInterchange;
	private int platformCount;
	private List<Gate> gates;
	private int currentPassengerCount = 0;
	private int x;
	private int y;
	private StationMaster stationMaster;

	public Station(String id, String name, Map<BusStop, Double> nearbyBusStops, Point geoCoordinates,
			Queue<Customer> passengerQueue, double kmFromHub, boolean isInterchange, int platformCount,
			List<Gate> gates, int currentPassengerCount, int x, int y, StationMaster stationMaster) {
		super();
		this.id = id;
		this.name = name;
		this.nearbyBusStops = nearbyBusStops;
		this.geoCoordinates = geoCoordinates;
		this.passengerQueue = passengerQueue;
		this.kmFromHub = kmFromHub;
		this.isInterchange = isInterchange;
		this.platformCount = platformCount;
		this.gates = gates;
		this.currentPassengerCount = currentPassengerCount;
		this.x = x;
		this.y = y;
		this.stationMaster = stationMaster;
	}

	public void addGate(Gate gate) {
		this.gates.add(gate);
	}

	// Logic: Khách vào trạm (tăng bộ đếm)
	public void passengerEnter() {
		this.currentPassengerCount++;
		System.out.println("Station " + name + ": +1 Passenger (Total: " + currentPassengerCount + ")");
	}

	// Logic: Khách ra trạm (giảm bộ đếm)
	public void passengerExit() {
		if (currentPassengerCount > 0) {
			this.currentPassengerCount--;
			System.out.println("Station " + name + ": -1 Passenger (Total: " + currentPassengerCount + ")");
		}
	}

	public double distanceTo(Station other) {
		return Math.sqrt(Math.pow(this.x - other.x, 2) + Math.pow(this.y - other.y, 2));
	}

	public void setStationMaster(StationMaster master) {
		this.stationMaster = master;
	}

	public Location getLocation() {
		// TODO Auto-generated method stub
		return null;
	}

//getter
	public int getCurrentPassengerCount() {
		return currentPassengerCount;
	}

	public List<Gate> getGates() {
		return gates;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

}
