package vehicle;

public abstract class RollingStock {
	protected String id;

	public RollingStock(String id) {
		this.id = id;
	}

	public String getId() {
		return id;
	}
}
