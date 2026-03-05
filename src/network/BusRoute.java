package network;

import java.util.List;

public class BusRoute {
	private String routeNumber;
	private String description;
	private String operatingHours;
	private double price;
	private List<BusStop> stops;

	

	public BusRoute(String routeNumber, String description, String operatingHours, double price, List<BusStop> stops) {
		super();
		this.routeNumber = routeNumber;
		this.description = description;
		this.operatingHours = operatingHours;
		this.price = price;
		this.stops = stops;
	}

	public String getRouteNumber() {
		return routeNumber;
	}

	public String getDescription() {
		return description;
	}

	public String getOperatingHours() {
		return operatingHours;
	}

	public double getPrice() {
		return price;
	}

	public List<BusStop> getStops() {
		return stops;
	}

}
