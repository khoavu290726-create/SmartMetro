package ticket;

import java.util.ArrayList;

//import metro.Enums.OrderStatus;

public class Order {
	private String orderID;
	private String customerID;
	private double totalPrice;
	private ArrayList<Ticket> tickets = new ArrayList<>();

	public Order(String orderID, String customerID, double totalPrice, ArrayList<Ticket> tickets) {
		super();
		this.orderID = orderID;
		this.customerID = customerID;
		this.totalPrice = totalPrice;
		if (tickets != null) {
			this.tickets = tickets;
		} else {
			this.tickets = new ArrayList<>();
		}
	}

	public void addTicket(Ticket t) {
		this.tickets.add(t);
		this.totalPrice += t.price; // Cộng dồn giá
	}

	public ArrayList<Ticket> getTickets() {
		return tickets;
	}

	public void setOrderID(String id) {
		this.orderID = id;
	}

	public void setCustomerID(String id) {
		this.customerID = id;
	}

	public void setTotalPrice(double price) {
		this.totalPrice = price;
	}

	public double getTotalPrice() {
		return totalPrice;
	}

	public boolean removeTicket(Ticket ticket) {
		// 1. Kiểm tra xem vé có trong danh sách không
		if (this.tickets.contains(ticket)) {

			// 2. Trừ tiền trước khi xóa (để đảm bảo tính đúng đắn)
			this.totalPrice -= ticket.price;

			// Xử lý lỗi làm tròn số thực (Floating point) nếu có
			if (this.totalPrice < 0) {
				this.totalPrice = 0;
			}

			// 3. Xóa vé khỏi list
			this.tickets.remove(ticket);

			System.out.println("Đã xóa vé " + ticket.getTicketId() + " khỏi đơn hàng.");
			return true;
		}

		System.out.println("Không tìm thấy vé trong đơn hàng này.");
		return false;
	}
}
