package ticket;

import java.time.LocalDateTime;

import enu.TicketStatus;
import network.Station;

//import metro.Enums.TicketStatus;

public abstract class Ticket {
	protected String ticketId;
	protected double price;
	protected TicketStatus ticketStatus;
	protected LocalDateTime issuedDate;
	protected Station tapInStation;
	protected LocalDateTime tapInTime;

	public Ticket(String ticketId, double price, TicketStatus ticketStatus, LocalDateTime issuedDate,
			Station tapInStation, LocalDateTime tapInTime) {
		super();
		this.ticketId = ticketId;
		this.price = price;
		this.ticketStatus = ticketStatus;
		this.issuedDate = issuedDate;
		this.tapInStation = tapInStation;
		this.tapInTime = tapInTime;
	}

// --- CÁC PHƯƠNG THỨC TRONG UML ---
	public void payTicket() {
		if (this.ticketStatus == TicketStatus.NEW) {
			this.ticketStatus = TicketStatus.PAID;
			System.out.println("Ticket " + ticketId + " paid successfully.");
		} else {
			System.out.println("Cannot pay. Ticket status is: " + ticketStatus);
		}
	}

	public void cancel() {
		if (this.ticketStatus == TicketStatus.NEW || this.ticketStatus == TicketStatus.PAID) {
			this.ticketStatus = TicketStatus.CANCELED;
			System.out.println("Ticket " + ticketId + " canceled.");
		}
	}

	// Phương thức trừu tượng: Mỗi loại vé tự định nghĩa cách kiểm tra hợp lệ
	public abstract boolean isValid(Station currentStation);

	// Tính giá vé dự kiến (Logic chung dựa trên khoảng cách)
	public double calculateFare(Station start, Station end) {
		// Logic tính giá cơ bản (ví dụ)
		return 5000 + (start.distanceTo(end) * 1000);
	}

	// --- CÁC PHƯƠNG THỨC HỖ TRỢ LOGIC GATE (Tap In / Tap Out) ---
	// Xử lý khi quẹt thẻ vào
	public void performTapIn(Station station) {
		this.tapInStation = station;
		this.tapInTime = LocalDateTime.now();
		// Lưu ý: Trong thực tế trạng thái có thể chuyển sang "IN_TRANSIT"
		// Nhưng UML không có trạng thái đó, ta có thể hiểu ngầm qua việc tapInStation
		// != null
	}

	// Xử lý khi quẹt thẻ ra (Sẽ được gọi bởi Gate)
	public double performTapOut(Station exitStation) {
		double fare = calculateFare(tapInStation, exitStation);
		// Logic trừ tiền hoặc kiểm tra tiền sẽ nằm ở lớp con hoặc PaymentService
		return fare;
	}

//getter
	public String getTicketId() {
		return ticketId;
	}

	public double getPrice() {
		return price;
	}

	public TicketStatus getTicketStatus() {
		return ticketStatus;
	}

	public Station getTapInStation() {
		return tapInStation;
	}

	public LocalDateTime getTapInTime() {
		return tapInTime;
	}
	public  LocalDateTime getIssuedDate() {
		return issuedDate;
	}

	// 1. Method ghi nhận thông tin khi vào cổng (Concrete method)
	public void setTapInInfo(Station station) {
		this.tapInStation = station;
		this.tapInTime = LocalDateTime.now();
		this.ticketStatus = TicketStatus.IN_TRANSIT; // Chuyển trạng thái đang đi
	}

	public abstract void deductBalance(double amount);

	public abstract void markUsed();

}
