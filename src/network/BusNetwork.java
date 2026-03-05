package network;

import java.util.ArrayList;
import java.util.List;

public class BusNetwork {
	private List<BusStop> allStops;

    

    public BusNetwork(List<BusStop> allStops) {
		super();
		this.allStops = allStops;
	}

	public List<BusRoute> getRoutesPassing(BusStop stop) {
        // Trong thực tế, bạn sẽ tìm trong DB hoặc danh sách
        // Ở đây giả lập trả về từ thuộc tính của BusStop (nếu đã liên kết 2 chiều)
        return new ArrayList<>(); // Cần implement logic tìm kiếm thực tế
    }

}
