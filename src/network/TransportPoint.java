package network;

import java.util.List;
import java.util.Objects;

public abstract class TransportPoint {
	protected String id;
	protected String name;
	protected String location; // Giả sử lưu dạng "x,y" hoặc tên đường
	protected double x;
	protected double y;

	

	public TransportPoint(String id, String name, String location, double x, double y) {
		super();
		this.id = id;
		this.name = name;
		this.location = location;
		this.x = x;
		this.y = y;
	}

	public abstract List<TransportPoint> getConnections();

	// Getters
	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getLocation() {
		return location;
	}

	// Override Equals & HashCode để dùng trong các thuật toán tìm kiếm (Set, Map)
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		TransportPoint that = (TransportPoint) o;
		return Objects.equals(id, that.id);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public String toString() {
		return name;
	}

	public double distanceTo(TransportPoint other) {
        if (other == null) return Double.MAX_VALUE;
        
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        
        // Công thức Pitago: căn bậc hai của (dx^2 + dy^2)
        return Math.sqrt(dx * dx + dy * dy);
    }
}
