package ticket;

import java.time.LocalDateTime;

import enu.TicketStatus;
import network.Station;

public class DailyTicket extends Ticket {
	private LocalDateTime expiryDate;

	public DailyTicket(String ticketId, double price, TicketStatus ticketStatus, LocalDateTime issuedDate,
			Station tapInStation, LocalDateTime tapInTime, LocalDateTime expiryDate) {
		super(ticketId, price, ticketStatus, issuedDate, tapInStation, tapInTime);
		this.expiryDate = expiryDate;
	}

// 1. Kiểm tra hợp lệ (Override từ Ticket)
	@Override
	public boolean isValid(Station currentStation) {
		// Nếu vé đã bị hủy hoặc đã đánh dấu hết hạn trước đó -> False
		if (this.ticketStatus == TicketStatus.CANCELED || this.ticketStatus == TicketStatus.EXPIRED) {
			return false;
		}

		// Kiểm tra thời gian: Nếu giờ hiện tại đã vượt quá hạn vé
		if (LocalDateTime.now().isAfter(expiryDate)) {
			System.out.println("Vé ngày đã hết hạn lúc: " + expiryDate);
			this.ticketStatus = TicketStatus.EXPIRED; // Cập nhật trạng thái ngay lập tức
			return false;
		}

		// Vé ngày không quan tâm trạm bắt đầu/kết thúc, chỉ cần còn hạn là Valid
		return true;
	}

	// 2. Trừ tiền (Override từ Ticket)
	@Override
	public void deductBalance(double amount) {
		// Vé ngày là dạng "Prepaid Pass" (Trả trước trọn gói).
		// Nên khi đi qua cổng ra, KHÔNG TRỪ thêm tiền nào cả.
		// Có thể để trống hoặc ghi log.
		System.out.println("Khách dùng vé ngày. Chuyến đi miễn phí cước chặng.");
	}

	// 3. Đánh dấu sử dụng (Override từ Ticket)
	// ĐIỂM KHÁC BIỆT LỚN SO VỚI SINGLE TICKET:
	@Override
	public void markUsed() {
		// SingleTicket: markUsed() -> chuyển thành USED (vứt đi).
		// DailyTicket: markUsed() -> chuyển về PAID (để đi tiếp chuyến sau).

		this.ticketStatus = TicketStatus.PAID;

		// Xóa thông tin check-in cũ để sẵn sàng cho lần tap-in tiếp theo
		this.tapInStation = null;
		this.tapInTime = null;

		System.out.println("Kết thúc chuyến đi. Vé ngày vẫn còn hiệu lực cho chuyến tiếp theo.");
	}

	// Getter cho expiryDate (nếu cần hiển thị)
	public LocalDateTime getExpiryDate() {
		return expiryDate;
	}
}
