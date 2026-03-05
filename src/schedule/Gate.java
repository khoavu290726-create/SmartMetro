package schedule;

import java.time.LocalDate;

import enu.GateType;
import enu.TicketStatus;
import network.Station;
import ticket.Ticket;

public class Gate {
	private String stationId; 
	private GateType gateType; 
	private boolean isOpen;
	private Station currentStation; 

	public Gate(String stationId, GateType gateType, boolean isOpen, Station currentStation) {
		super();
		this.stationId = stationId;
		this.gateType = gateType;
		this.isOpen = isOpen;
		this.currentStation = currentStation;
	}

	// Hàm mở cổng
	private void openGate() {
		this.isOpen = true;
		System.out.println("Gate " + gateType + " OPENED at " + currentStation.getName());
		// Sau vài giây sẽ tự đóng (logic phần cứng)
	}

	// Logic chính: Quét vé
	public boolean scanTicket(Ticket ticket) {
        // 1. Kiểm tra tính hợp lệ (Gọi tính đa hình)
        // Nếu là SingleTicket -> Check trạm start
        // Nếu là Daily/Monthly -> Check ngày hết hạn
        if (!ticket.isValid(this.currentStation)) {
            System.out.println("Vé không hợp lệ tại trạm này hoặc đã hết hạn!");
            return false;
        }

        // 2. Xử lý Logic Cổng
        if (this.gateType == GateType.ENTRY) {
            // Ghi nhận trạm vào
            ticket.performTapIn(this.currentStation);
            System.out.println("Mời vào. Check-in tại: " + currentStation.getName());
        } else {
            // Cổng ra: Tính toán và trừ vé
            double fare = ticket.performTapOut(this.currentStation);
            System.out.println("Mời ra. Phí chặng này: " + fare);
        }
        
        return true;
    }

	// --- XỬ LÝ CỔNG VÀO (ENTRY) ---
	private boolean processEntry(Ticket ticket) {
		// 1. Kiểm tra vé có hợp lệ về mặt thời gian/địa điểm không
		if (!ticket.isValid(currentStation)) {
			System.out.println("ENTRY DENIED: Vé không hợp lệ.");
			return false;
		}

		// 2. Kiểm tra trạng thái vé (Phải là Mới hoặc Đã thanh toán)
		if (ticket.getTicketStatus() != TicketStatus.NEW && ticket.getTicketStatus() != TicketStatus.PAID) {
			System.out.println("ENTRY DENIED: Trạng thái vé không đúng (" + ticket.getTicketStatus() + ")");
			return false;
		}
		// 3. Ghi nhận thông tin vào trạm
		ticket.setTapInInfo(currentStation);

		// 4. Mở cổng
		openGate();
		return true;
	}
	// --- XỬ LÝ CỔNG RA (EXIT) ---
    private boolean processExit(Ticket ticket) {
        // 1. Kiểm tra xem khách đã check-in chưa
        if (ticket.getTicketStatus() != TicketStatus.IN_TRANSIT) {
            System.out.println("EXIT DENIED: Vé chưa check-in đầu vào.");
            return false;
        }

        // 2. Tính toán giá vé dựa trên chặng đi
        Station entryStation = ticket.getTapInStation();
        double fare = calculateFare(entryStation, currentStation);
        System.out.println("Fare calculated: " + fare);

        // 3. Thực hiện trừ tiền hoặc kiểm tra số dư
        try {
            ticket.deductBalance(fare); // Sẽ ném lỗi nếu không đủ tiền
            ticket.markUsed();          // Đánh dấu vé đã dùng xong
            openGate();
            return true;
        } catch (Exception e) {
            System.out.println("EXIT DENIED: " + e.getMessage());
            return false;
        }
    }

    // Helper: Tính giá vé (Logic nghiệp vụ)
    private double calculateFare(Station start, Station end) {
        // Giả sử giá vé cơ bản 5000 + 1000 cho mỗi km khoảng cách
        double distance = start.distanceTo(end);
        return 5000 + (distance * 1000);
    }

	public String getStationId() {
		return stationId;
	}

	public void setStationId(String stationId) {
		this.stationId = stationId;
	}

	public GateType getGateType() {
		return gateType;
	}

	public void setGateType(GateType gateType) {
		this.gateType = gateType;
	}

	public boolean isOpen() {
		return isOpen;
	}

	public void setOpen(boolean isOpen) {
		this.isOpen = isOpen;
	}

	public Station getCurrentStation() {
		return currentStation;
	}

	public void setCurrentStation(Station currentStation) {
		this.currentStation = currentStation;
	}
    
}
