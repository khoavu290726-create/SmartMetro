package network;

public class Section {
	private Station startStation;
	private Station endStation;
	private double distance;
	private double priceForSelling;

	public Section(Station startStation, Station endStation, double distance, double priceForSelling) {
		super();
		this.startStation = startStation;
		this.endStation = endStation;
		this.distance = distance;
		this.priceForSelling = priceForSelling;
	}
	//getter and setter
	public void setDistance(double distance) {
		if (distance < 0) {
			throw new IllegalArgumentException("Distance cannot be negative");
		}
		this.distance = distance;
	}

	public Station getStartStation() {
		return startStation;
	}

	public void setStartStation(Station startStation) {
		this.startStation = startStation;
	}

	public Station getEndStation() {
		return endStation;
	}

	public void setEndStation(Station endStation) {
		this.endStation = endStation;
	}

	public double getDistance() {
		return distance;
	}

	public double getPriceForSelling() {
		return priceForSelling;
	}

	public void setPriceForSelling(double priceForSelling) {
		this.priceForSelling = priceForSelling;
	}

}
