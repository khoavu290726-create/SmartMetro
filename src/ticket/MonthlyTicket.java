package ticket;

import java.time.LocalDateTime;

import enu.TicketStatus;
import network.Station;



public class MonthlyTicket extends Ticket {
	private String customerID; // Vé tháng định danh
	private LocalDateTime expiryDate;

	public MonthlyTicket(String ticketId, double price, TicketStatus ticketStatus, LocalDateTime issuedDate,
			Station tapInStation, LocalDateTime tapInTime, String customerID, LocalDateTime expiryDate) {
		super(ticketId, price, ticketStatus, issuedDate, tapInStation, tapInTime);
		this.customerID = customerID;
		this.expiryDate = expiryDate;
	}

	@Override
	public boolean isValid(Station currentStation) {
		if (this.ticketStatus != TicketStatus.PAID)
			return false;

		// Kiểm tra hết hạn
		if (LocalDateTime.now().isAfter(expiryDate)) {
			this.ticketStatus = TicketStatus.EXPIRED;
			return false;
		}

		// Có thể thêm logic kiểm tra: CustomerID của vé có khớp với người đang quẹt
		// không?
		// (Giả sử hệ thống có nhận diện khuôn mặt hoặc vân tay)

		return true;
	}

	// 2. Trừ tiền: Vé tháng đi "miễn phí" từng chặng (vì đã trả tiền cục)
	@Override
	public void deductBalance(double amount) {
		// Không làm gì cả, hoặc log lại chuyến đi.
		System.out.println("Vé tháng: Chuyến đi được bao gồm trong gói cước.");
	}

	// 3. Đánh dấu dùng xong: Vé tháng dùng xong 1 chuyến thì VẪN DÙNG ĐƯỢC TIẾP
	@Override
	public void markUsed() {
		// Reset trạng thái về PAID để sẵn sàng cho chuyến tiếp theo
		this.ticketStatus = TicketStatus.PAID;

		// Xóa thông tin tap-in cũ để tránh lỗi
		this.tapInStation = null;
		this.tapInTime = null;
	}

	public LocalDateTime getExpiryDate() {
		return expiryDate;
	}

	

}
