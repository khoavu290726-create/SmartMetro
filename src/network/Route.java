package network;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Route {
	private String id;
	private LinkedList<Section> sections; // một danh sách các đoạn đường
	private ArrayList<Station> stations; // một mảng trạm
	private String name;

	

	public Route(String id, LinkedList<Section> sections, ArrayList<Station> stations, String name) {
		super();
		this.id = id;
		this.sections = sections;
		this.stations = stations;
		this.name = name;
	}

	// Logic: Thêm đoạn đường vào tuyến (Kiểm tra tính liên tục)
	public void addSection(Section section) {
		if (!sections.isEmpty()) {
			Station lastStation = sections.getLast().getEndStation();
			if (!lastStation.equals(section.getStartStation())) {
				System.out.println("ERROR: Route discontinuity! Cannot connect " + lastStation.getName() + " to "
						+ section.getStartStation().getName());
				return;
			}
		}
		sections.add(section);
	}

	// Logic: Tính khoảng cách giữa 2 trạm trên tuyến này
	public double getDistance(Station start, Station end) {
		double totalDist = 0;
		boolean counting = false;

		// Duyệt qua các đoạn đường
		for (Section sec : sections) {
			// Bắt đầu đếm khi gặp trạm bắt đầu
			if (sec.getStartStation().equals(start)) {
				counting = true;
			}

			if (counting) {
				totalDist += sec.getDistance();
				// Dừng đếm khi đến trạm đích
				if (sec.getEndStation().equals(end)) {
					return totalDist;
				}
			}
		}

		return -1; // Trả về -1 nếu không tìm thấy đường nối giữa 2 trạm trên tuyến này
	}

//tính tổng  giá vé lưu thông giữa hai trạm
	public double calTotalPrice(Station start, Station end) {
		if (start.equals(end))
			return 0;
		double totalPrice = 0.0;
		boolean isCounting = false;
		boolean foundEnd = false;
		for (Section s : sections) {
			if (s.getStartStation().equals(start))
				isCounting = true;
			if (isCounting) {
				totalPrice += s.getPriceForSelling();
				if (s.getEndStation().equals(end)) {
					foundEnd = true;
					break;
				}
			}
		}
		if (!foundEnd)
			return -1;
		return totalPrice;

	}
	//getter

	public String getId() {
		return id;
	}

	public LinkedList<Section> getSections() {
		return sections;
	}

	public ArrayList<Station> getStations() {
		return stations;
	}

	public String getName() {
		// TODO Auto-generated method stub
		return name;
	}

}
