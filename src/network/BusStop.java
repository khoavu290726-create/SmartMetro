package network;

import java.util.ArrayList;
import java.util.List;

public class BusStop extends TransportPoint {
	private List<BusRoute> servingRoutes; // Các tuyến xe buýt đi qua trạm này


	public BusStop(String id, String name, String location, double x, double y, List<BusRoute> servingRoutes) {
		super(id, name, location, x, y);
		this.servingRoutes = servingRoutes;
	}

	public void addRoute(BusRoute route) {
        this.servingRoutes.add(route);
    }

    @Override
    public List<TransportPoint> getConnections() {
        List<TransportPoint> connections = new ArrayList<>();
        // Logic: Lấy các trạm tiếp theo từ các tuyến xe buýt đi qua trạm này
        for (BusRoute route : servingRoutes) {
             // Giả sử logic lấy trạm tiếp theo nằm ở đây
        }
        return connections;
    }
    
}
