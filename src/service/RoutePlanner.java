package service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

import network.BusNetwork;
import network.MetroNetwork;
import network.TransportPoint;
import routing.SearchNode;
import schedule.Itinerary;

public class RoutePlanner {
	private BusNetwork busNetwork;
    private MetroNetwork metroNetwork;

    public RoutePlanner(BusNetwork bus, MetroNetwork metro) {
        this.busNetwork = bus;
        this.metroNetwork = metro;
    }

    public Itinerary findBestRoute(TransportPoint start, TransportPoint end) {
        // Triển khai thuật toán A* (A-Star)
        PriorityQueue<SearchNode> openSet = new PriorityQueue<>();
        // Giả sử hàm heuristic tính khoảng cách
        openSet.add(new SearchNode(start, null, null, 0, estimateHeuristic(start, end)));

        while (!openSet.isEmpty()) {
            SearchNode current = openSet.poll();

            if (current.getCurrentPoint().equals(end)) {
                return constructItinerary(current);
            }

            List<SearchNode> neighbors = expandNode(current);
            for (SearchNode neighbor : neighbors) {
                // Logic thêm vào openSet nếu tìm thấy đường tốt hơn
                openSet.add(neighbor); 
            }
        }
        return null; // Không tìm thấy đường
    }

    public List<SearchNode> expandNode(SearchNode node) {
        List<SearchNode> successors = new ArrayList<>();
        TransportPoint currentPoint = node.getCurrentPoint();

        // Lấy các điểm kết nối từ Bus hoặc Metro
        List<TransportPoint> connections = currentPoint.getConnections();
        
        for (TransportPoint nextPoint : connections) {
            double newGCost = node.getGCost() + 10; // Giả sử chi phí di chuyển là 10
            double hCost = 0; // Cần hàm tính heuristic thực tế
            
            successors.add(new SearchNode(nextPoint, node, null, newGCost, hCost));
        }
        
        return successors;
    }

    private Itinerary constructItinerary(SearchNode endNode) {
        // Truy ngược từ endNode về startNode thông qua previousNode để tạo Itinerary
        return new Itinerary(new ArrayList<>(), endNode.getGCost());
    }

    private double estimateHeuristic(TransportPoint start, TransportPoint end) {
        return 0; // Cần implement: Ví dụ khoảng cách chim bay (Euclidean distance)
    }
}
