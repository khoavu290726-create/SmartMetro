package schedule;

import network.TransportPoint;

public class RouteSegment {
	private TransportPoint startPoint;
	private TransportPoint endPoint;
	private double expectedTime;
	

	public RouteSegment(TransportPoint start, TransportPoint end, double time) {
		this.startPoint = start;
		this.endPoint = end;
		this.expectedTime = time;
	}

	public double getExpectedTime() {
		return expectedTime;
	}

	public TransportPoint getStartPoint() {
		return startPoint;
	}

	public TransportPoint getEndPoint() {
		return endPoint;
	}
}
