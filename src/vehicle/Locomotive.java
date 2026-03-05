package vehicle;

public class Locomotive extends RollingStock {
	private double power;
	private double speed;

	public Locomotive(String id, double power, double speed) {
		super(id);
		this.power = power;
		this.speed = speed;
	}

	@Override
	public String getId() {
		return id;
	}

	public Double getMaxSpeed() {
		// TODO Auto-generated method stub
		return speed;
	}
}
