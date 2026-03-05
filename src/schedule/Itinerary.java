package schedule;

import java.util.ArrayList;
import java.util.List;

public class Itinerary {
	private double totalPrice;
	private double totalDuration;
	private List<RouteSegment> segments;

	

	public Itinerary(double totalPrice, double totalDuration, List<RouteSegment> segments) {
		super();
		this.totalPrice = totalPrice;
		this.totalDuration = totalDuration;
		this.segments = segments;
	}


	private double calculateTotalDuration() {
		return segments.stream().mapToDouble(RouteSegment::getExpectedTime).sum();
	}

	// Getters
	public double getTotalPrice() {
		return totalPrice;
	}

	public double getTotalDuration() {
		return totalDuration;
	}
	public Itinerary(Object object, double gCost) {}
	public List<RouteSegment> getSegments() {
		return segments;
	}
}
