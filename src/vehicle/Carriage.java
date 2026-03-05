package vehicle;

public class Carriage extends RollingStock {
	private int numberOfSeats;

	public Carriage(String id, int numberOfSeats) {
		super(id);
		this.numberOfSeats = numberOfSeats;
	}

	public int getNumberOfSeats() {
		return numberOfSeats;
	}
	public String getId() {
		// TODO Auto-generated method stub
		return id;
	}
}
