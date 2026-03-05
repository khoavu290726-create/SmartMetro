package service;

import java.util.List;

import network.Section;

public class CombinedRoute {
	private List<Section> path;
	private double totalDistance;

	public CombinedRoute(List<Section> path) {
		this.path = path;
		this.calculateTotalDistance();
	}

	private void calculateTotalDistance() {
		this.totalDistance = 0;
		if (path != null) {
			// Giả sử Section có hàm getDistance()
			// for (Section s : path) this.totalDistance += s.getDistance();
		}
	}

	public List<Section> getPath() {
		return path;
	}

	// Thêm logic hiển thị nếu cần
	@Override
	public String toString() {
		return "Lộ trình kết hợp có " + (path != null ? path.size() : 0) + " chặng.";
	}
}