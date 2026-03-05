package service;

import java.util.List;

import network.Location;
import network.MetroNetwork;
import network.Section;

public class NavigationService {
	private MetroNetwork metroNetwork;

	public NavigationService(MetroNetwork metroNetwork) {
		this.metroNetwork = metroNetwork;
	}

	// Phương thức vẫn giữ nguyên chữ kí như trong sơ đồ UML
	public CombinedRoute findCombinedRoute(Location start, Location end) {
		// 1. Giả sử tìm được đường từ MetroNetwork
		// (Trong thực tế cần convert Location -> Station trước)
		List<Section> sections = metroNetwork.getShortestPath(null, null);

		// 2. Trả về đối tượng CombinedRoute (là lớp con bên dưới)
		return new CombinedRoute(sections);
	}
}
