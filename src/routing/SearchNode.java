package routing;

import network.TransportPoint;

public class SearchNode implements Comparable<SearchNode> {
	private TransportPoint currentPoint;
	private SearchNode previousNode; // Để truy vết lại đường đi
	private String arrivedBy; // Đến bằng phương tiện gì (Bus số mấy, Metro...)
	private double gCost; // Chi phí từ điểm bắt đầu đến đây
	private double hCost; // Chi phí ước lượng từ đây đến đích

	

	public SearchNode(TransportPoint currentPoint, SearchNode previousNode, String arrivedBy, double gCost,
			double hCost) {
		super();
		this.currentPoint = currentPoint;
		this.previousNode = previousNode;
		this.arrivedBy = arrivedBy;
		this.gCost = gCost;
		this.hCost = hCost;
	}

	// F-Cost = G + H
	public double getTotalCost() {
		return gCost + hCost;
	}

	@Override
	public int compareTo(SearchNode other) {
		// So sánh để PriorityQueue sắp xếp node có chi phí thấp nhất lên đầu
		return Double.compare(this.getTotalCost(), other.getTotalCost());
	}

	// Getters
	public TransportPoint getCurrentPoint() {
		return currentPoint;
	}

	public SearchNode getPreviousNode() {
		return previousNode;
	}

	public double getGCost() {
		return gCost;
	}
}
