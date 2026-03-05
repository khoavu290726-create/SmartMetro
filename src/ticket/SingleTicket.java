package ticket;

import java.time.LocalDateTime;

import enu.TicketStatus;
import network.Station;

//import metro.Enums.TicketStatus;

public class SingleTicket extends Ticket {
	private Station startStation;
    private Station endStation;
    private boolean isReturn;

   
    

	public SingleTicket(String ticketId, double price, TicketStatus ticketStatus, LocalDateTime issuedDate,
			Station tapInStation, LocalDateTime tapInTime, Station startStation, Station endStation, boolean isReturn) {
		super(ticketId, price, ticketStatus, issuedDate, tapInStation, tapInTime);
		this.startStation = startStation;
		this.endStation = endStation;
		this.isReturn = isReturn;
	}

	@Override
    public boolean isValid(Station currentStation) {
        // 1. Kiểm tra trạng thái cơ bản
        if (this.ticketStatus != TicketStatus.PAID) {
            return false;
        }
        // 2. Logic kiểm tra cổng vào (Entry Check)
        // Nếu chưa tap-in (đang ở cổng vào), trạm hiện tại phải là trạm startStation đã mua
        if (this.tapInStation == null) {
            return currentStation.getId().equals(startStation.getId());
        }
     // 3. Logic kiểm tra cổng ra (Exit Check) được xử lý riêng tại Gate hoặc performTapOut
        return true; 
    }
    
    // Khi dùng xong vé lượt, vé sẽ hết hạn
    @Override
    public double performTapOut(Station exitStation) {
        double realFare = super.performTapOut(exitStation);
        // Kiểm tra xem khách có đi quá trạm đã mua không?
        // Nếu đi xa hơn vé đã mua, có thể bắt nộp phạt (Logic mở rộng)
        this.ticketStatus = TicketStatus.USED; // Đánh dấu đã dùng
        return realFare;
    }
    @Override
    public void deductBalance(double amount) {
        // Với vé lượt (Single), tiền đã trả trước (Prepaid).
        // Ta chỉ kiểm tra xem giá vé mua (this.price) có đủ trả cho chặng đường này (amount) không.
        if (this.price < amount) {
            throw new RuntimeException("Vé không đủ tiền cho chặng đường dài này!");
        }
        // Nếu đủ thì ok, không cần trừ vào biến price vì vé này chỉ dùng 1 lần.
    }
    @Override
    public void markUsed() {
        this.ticketStatus = TicketStatus.USED;
    }

	public LocalDateTime getIssuedDate() {
		// TODO Auto-generated method stub
		return issuedDate ;
	}


}
