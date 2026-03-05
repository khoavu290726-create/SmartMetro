package network;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class MetroNetwork {
	private Map<String, Station> stations;
    private Station station; 
    private List<Section> sections;
    private Location destination;

    
    public MetroNetwork(Map<String, Station> stations, Station station, List<Section> sections, Location destination) {
		super();
		this.stations = stations;
		this.station = station;
		this.sections = sections;
		this.destination = destination;
	}

	// Phương thức 1: addStation
    public void addStation(Station s) {
        if (s != null) {
            this.stations.put(s.getId(), s);
        }
    }

    // Phương thức 2: addSection
    public void addSection(Section s) {
        if (s != null) {
            this.sections.add(s);
        }
    }

    // Phương thức 3: getShortestPath
    // Xử lý logic tìm đường dựa trên dữ liệu sections đang có
    public List<Section> getShortestPath(Station start, Station end) {
        // Kiểm tra dữ liệu đầu vào
        if (!stations.containsValue(start) || !stations.containsValue(end)) {
            return new ArrayList<>();
        }

        // Logic tìm đường (Ví dụ đơn giản hóa thuật toán Dijkstra/BFS trên danh sách Sections)
        // Ở đây giả lập logic tìm kiếm để trả về List<Section> đúng kiểu dữ liệu
        List<Section> path = new ArrayList<>();
        
        // Giả sử tìm thấy 1 đoạn nối trực tiếp (logic thực tế sẽ phức tạp hơn)
        for (Section sec : sections) {
            // Logic demo: nếu có đường nối thẳng
            if (sec.getStartStation().equals(start) && sec.getEndStation().equals(end)) {
                path.add(sec);
                return path;
            }
        }
        
        return path; // Trả về danh sách rỗng nếu không tìm thấy
    }

    // Getter/Setter cho thuộc tính 'station' và 'destination' nếu cần (dù sơ đồ chỉ hiện private field)
    public void setDestination(Location destination) {
        this.destination = destination;
    }
}
