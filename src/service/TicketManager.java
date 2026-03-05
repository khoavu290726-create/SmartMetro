package service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.stream.Collectors;

import enu.TicketStatus;
import enu.TicketType;
import network.Route;
import network.Station;
import ticket.DailyTicket;
import ticket.MonthlyTicket;
import ticket.Order;
import ticket.SingleTicket;
import ticket.Ticket;

//import metro.Enums.TicketType;

public class TicketManager {
	private Map<String, Ticket> ticketData;
	private Route route;
	private ArrayList<Order> generatedOrdersList;
	private TreeMap<LocalDate, Double> dailyRevenue;

	public TicketManager(Map<String, Ticket> ticketData, Route route, ArrayList<Order> generatedOrdersList,
			TreeMap<LocalDate, Double> dailyRevenue) {
		super();
		this.ticketData = ticketData;
		this.route = route;
		this.generatedOrdersList = generatedOrdersList;
		this.dailyRevenue = dailyRevenue;
	}

	// --- 2. CORE METHODS: CHECK-IN & VALIDATE ---
	// Method: checkInTicket(ticketID: String): void
	// Chức năng: Xử lý logic khi vé được check-in (có thể gọi từ Gate)
	public void checkInTicket(String ticketID) {
		Ticket t = ticketData.get(ticketID);
		if (t != null) {
			// Lưu ý: Trong thực tế cần biết trạm nào, nhưng UML chỉ yêu cầu ticketID
			// Ta có thể chuyển trạng thái vé sang IN_TRANSIT
			System.out.println("Processing check-in for ticket: " + ticketID);
			// t.setTapInInfo(???); // Cần trạm cụ thể để tap-in đúng nghĩa
		} else {
			System.out.println("Ticket ID not found: " + ticketID);
		}
	}

	// Method: checkValidGateOfTicket(...)
	public boolean checkValidGateOfTicket(String ticketID, Station s) {
		Ticket t = ticketData.get(ticketID);
		return t != null && t.isValid(s);
	}

	// Method: cancelTicket(ticketID: String): boolean
	public boolean cancelTicket(String ticketID) {
		Ticket t = ticketData.get(ticketID);
		if (t != null) {
			t.cancel(); // Chuyển trạng thái sang CANCELED
			return true;
		}
		return false;
	}

	// --- 3. CORE METHODS: BUY TICKETS ---
	// Overload 1: Mua vé theo CustomerID (Vé tháng/ngày)
	public Ticket buyTicket(TicketType type, String customerID) {
		if (type == TicketType.DAILY) {
			return handleBuyDailyTicket();
		} else if (type == TicketType.MONTHLY) {
			return handleBuyMonthlyTicket(); // Lưu ý: Logic cần customerID nhưng UML hàm handle không có tham số
		}
		return null;
	}

	// Overload 2: Mua vé theo Start/End (Vé lượt)
	public Ticket buyTicket(TicketType type, Station startStation, Station endStation) {
		if (type == TicketType.SINGLE) {
			return handleBuySingleTicket(startStation, endStation);
		}
		return null;
	}

	// --- 4. HANDLE METHODS (Theo sơ đồ) ---
	// public handleBuySingleTicket(...)
	public Ticket handleBuySingleTicket(Station startStation, Station endStation) {
		String id = generateID();
		double price = 10000; // Hoặc logic tính giá: startStation.distanceTo(endStation) * 1000
		// Tạo vé Single (Constructor: id, price, start, end, isReturn)
		SingleTicket ticket = new SingleTicket(
		        id, 
		        price, 
		        TicketStatus.NEW,       // <--- QUAN TRỌNG: Phải là NEW để payTicket hoạt động
		        LocalDateTime.now(),    // <--- Nên để thời gian hiện tại thay vì null
		        null, 
		        null, 
		        startStation, 
		        endStation, 
		        false
		    );

		registerOrder(ticket, "GUEST");
		return ticket;
	}

	// public handleBuyDailyTicket()
	public Ticket handleBuyDailyTicket() {
		String id = generateID();
	    double price = 50000;
	    // Sửa trạng thái thành TicketStatus.NEW
	    DailyTicket ticket = new DailyTicket(id, price, TicketStatus.NEW, LocalDateTime.now(), null, null, LocalDateTime.now().plusDays(1));
	    registerOrder(ticket, "GUEST");
	    return ticket;
	}

	// public handleBuyMonthlyTicket()
	// Lưu ý: Trong UML hàm này không có tham số, nhưng thực tế Vé tháng cần
	// CustomerID.
	// Tôi sẽ giả định CustomerID được xử lý bên trong hoặc truyền vào logic tạm
	// thời.
	public Ticket handleBuyMonthlyTicket() {
		String id = generateID();
		double price = 200000;
		// Giả sử customerID lấy từ context hoặc mặc định nếu UML không cho truyền vào
		String defaultCustID = "UNKNOWN_CUST";
		MonthlyTicket ticket = new MonthlyTicket(id, price, null, null, null, null, defaultCustID, null);
		registerOrder(ticket, defaultCustID);
		return ticket;
	}

	// --- 5. ORDER & REVENUE LOGIC ---
	// Hàm hỗ trợ để lưu Ticket và tạo Order (Common Logic)
	private void registerOrder(Ticket ticket, String customerID) {
		ticketData.put(ticket.getTicketId(), ticket);
		ticket.payTicket(); // Set status PAID
		Order order = new Order(generateID(), customerID, 0, new ArrayList<>());
		order.addTicket(ticket);
		saveOrder(order);
	}

	// public saveOrder(order: Order): void
	public void saveOrder(Order order) {
		generatedOrdersList.add(order);
		// Cập nhật doanh thu (Mặc định lấy ngày hiện tại vì Order không có ngày)
		LocalDate today = LocalDate.now();
		double currentRev = dailyRevenue.getOrDefault(today, 0.0);
		dailyRevenue.put(today, currentRev + order.getTotalPrice());
	}

	// public getDailyRevenue(date: LocalDate): double
	public double getDailyRevenue(LocalDate date) {
		return dailyRevenue.getOrDefault(date, 0.0);
	}

	// --- 6. REPORTING METHODS (CÁC METHOD BẠN BÁO THIẾU) ---
	// Method: generateDailyReport(): void
	// Chức năng: In báo cáo ra màn hình console
	public void generateDailyReport() {
		LocalDate today = LocalDate.now();
		System.out.println("=== DAILY REPORT: " + today + " ===");
		System.out.println("Total Revenue: " + getDailyRevenue(today));
		Map<TicketType, Long> soldMap = getTicketsSoldReport(today);
		soldMap.forEach((type, count) -> {
			System.out.println("- " + type + ": " + count + " tickets");
		});
	}

	// Method: getTicketsSoldReport(date: LocalDate): Map<TicketType>
	public Map<TicketType, Long> getTicketsSoldReport(LocalDate date) {
		Map<TicketType, Long> report = new HashMap<>();
		// Duyệt qua tất cả Order (vì Order không có ngày nên giả sử lọc theo ngày tạo
		// order - logic cần thêm vào Order hoặc xử lý tạm)
		// Ở đây giả định tất cả order trong generatedOrdersList là của ngày cần báo cáo
		// (đơn giản hóa)
		for (Order order : generatedOrdersList) {
			// Lấy list vé từ order
			// Do Order class của bạn chưa có getTickets(), cần thêm vào Order hoặc sửa
			// access level
			// Giả sử order.getTickets() tồn tại:
			/*
			 * for (Ticket t : order.getTickets()) { TicketType type =
			 * getTypeFromInstance(t); report.put(type, report.getOrDefault(type, 0L) + 1);
			 * }
			 */
		}
		return report; // Trả về map rỗng hoặc map kết quả
	}

	// Method: getRevenueSortedByDate(descending: boolean): Map<LocalDate, Double>
	public Map<LocalDate, Double> getRevenueSortedByDate(boolean descending) {
		if (descending) {
			return dailyRevenue.descendingMap();
		}
		return dailyRevenue;
	}

	// Method: getTopRevenueStations(): TreeMap<Double, List<Station>>
	// Chức năng: Tìm xem Trạm nào bán được nhiều tiền nhất
	public TreeMap<Double, List<Station>> getTopRevenueStations() {
		// 1. Tính doanh thu cho từng trạm (Chỉ áp dụng với SingleTicket có
		// StartStation)
		Map<Station, Double> stationRevenue = new HashMap<>();
		for (Ticket t : ticketData.values()) {
			if (t instanceof SingleTicket) {
				// Giả định SingleTicket có method getStartStation() (cần thêm vào SingleTicket
				// nếu chưa có)
				// Station s = ((SingleTicket) t).getStartStation();
				// stationRevenue.put(s, stationRevenue.getOrDefault(s, 0.0) + t.price);
			}
		}
		// 2. Đảo ngược Map để Key là Doanh Thu (Double)
		TreeMap<Double, List<Station>> sortedStats = new TreeMap<>(Collections.reverseOrder());
		for (Map.Entry<Station, Double> entry : stationRevenue.entrySet()) {
			Station s = entry.getKey();
			Double revenue = entry.getValue();
			// Nếu doanh thu này chưa có trong map, tạo list mới
			sortedStats.putIfAbsent(revenue, new ArrayList<>());
			sortedStats.get(revenue).add(s);
		}
		return sortedStats;
	}

	// --- HELPER ---
	private String generateID() {
		return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
	}

	// Helper để xác định Enum từ Class Instance
	private TicketType getTypeFromInstance(Ticket t) {
		if (t instanceof SingleTicket)
			return TicketType.SINGLE;
		if (t instanceof DailyTicket)
			return TicketType.DAILY;
		if (t instanceof MonthlyTicket)
			return TicketType.MONTHLY;
		return null;
	}

	public Ticket handleBuySingleTicket(String customerId, String id, String id2) {
		// TODO Auto-generated method stub
		return null;
	}
	public void printDailyReport(LocalDate reportDate) {
        int totalTickets = 0;
        double totalRevenue = 0.0;

        System.out.println("\n=== BÁO CÁO DOANH THU NGÀY " + reportDate + " ===");
        // Kiểm tra null để tránh lỗi NPE nếu ticketData chưa được khởi tạo
        if (this.ticketData == null || this.ticketData.isEmpty()) {
            System.out.println("Không có dữ liệu vé nào trong hệ thống.");
            return;
        }

        System.out.printf("%-15s %-15s %-20s\n", "Mã Vé", "Loại Vé", "Giá Tiền");
        System.out.println("----------------------------------------------------");

        for (Ticket t : ticketData.values()) {
            // Kiểm tra t và issuedDate khác null để tránh lỗi
            if (t != null && t.getIssuedDate() != null) {
                if (t.getIssuedDate().toLocalDate().equals(reportDate) 
                    && (t.getTicketStatus() == TicketStatus.PAID || t.getTicketStatus() == TicketStatus.USED)) {
                    
                    totalTickets++;
                    totalRevenue += t.getPrice();

                    System.out.printf("%-15s %-15s %,.0f VNĐ\n", 
                        t.getTicketId(), 
                        t.getClass().getSimpleName(), 
                        t.getPrice());
                }
            }
        }

        System.out.println("----------------------------------------------------");
        System.out.println("📊 TỔNG KẾT:");
        System.out.println("🔹 Tổng số lượng vé bán ra: " + totalTickets);
        System.out.println("💰 Tổng doanh thu: " + String.format("%,.0f VNĐ", totalRevenue));
    }
}
