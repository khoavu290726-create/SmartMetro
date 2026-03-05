package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

import network.*;
import person.*;
import vehicle.*;
import schedule.*;
import service.*;
import ticket.*;
import enu.*;

public class MetroOperationsTest {

    // ==========================================
    // 1. TEST QUẢN LÝ ĐỘI TÀU (VEHICLE MANAGEMENT)
    // ==========================================
    @Test
    public void testTrainAssembly() {
        System.out.println("\n--- Test Train Assembly (Lắp ráp tàu) ---");

        // 1. Tạo đầu máy (Locomotive)
        Locomotive dauMay = new Locomotive("LOCO-01", 5000, 120.0); // ID, Công suất, Tốc độ
        
        // 2. Tạo toa khách (Carriage)
        Carriage toa1 = new Carriage("CARR-01", 50); // 50 ghế
        Carriage toa2 = new Carriage("CARR-02", 50); // 50 ghế

        // 3. Tạo đoàn tàu và lắp ráp
        LinkedList<RollingStock> doanTau = new LinkedList<>();
        Train t1 = new Train("VN-METRO-01", doanTau);

        t1.addRollingStock(dauMay);
        t1.addRollingStock(toa1);
        t1.addRollingStock(toa2);

        // 4. Kiểm tra logic tính tổng số ghế (Phải là 100)
        System.out.println(t1.toString());
        assertEquals(100, t1.getTotalOfSeats(), "Tổng số ghế của tàu phải là 50 + 50 = 100");
        
        // Kiểm tra xem đầu máy có đúng tốc độ không
        assertEquals(120.0, dauMay.getMaxSpeed(), "Tốc độ đầu máy phải là 120km/h");
    }

    // ==========================================
    // 2. TEST QUẢN LÝ NHÂN SỰ (STAFF MANAGEMENT)
    // ==========================================
    @Test
    public void testStaffOperations() {
        System.out.println("\n--- Test Staff Operations (Nhân sự) ---");

        // 1. Test Trưởng ga (StationMaster)
        Station gaBenThanh = new Station("S1", "Ga Bến Thành", null, null, null, 0, true, 4, null, 0, 0, 0, null);
        StationMaster truongGa = new StationMaster("SM001", "Vũ đăng khoa", "Manager", 20000000, null);
        
        truongGa.assignStation(gaBenThanh);
        truongGa.work(); // In ra log giám sát

        assertEquals("Ga Bến Thành", truongGa.getAssignedStation().getName());

        // 2. Test Tài xế (Driver)
        Driver taiXe = new Driver("DR001", "Nguyễn Văn A", "Driver", 15000000, new ArrayList<>());
        
        // Tạo một chuyến đi giả (Trip)
        Train train = new Train("T1", new LinkedList<>());
        Trip chuyenDi = new Trip("TRIP-101", train, LocalTime.now(), LocalTime.now().plusHours(1), Direction.OUTBOUND, null, TripStatus.SCHEDULED, null, null, 0, null, 0, null, null);
        
        taiXe.assignTrip(chuyenDi);
        taiXe.work();

        assertEquals(taiXe, chuyenDi.getDriver(), "Chuyến đi phải ghi nhận đúng tài xế được phân công");
        assertEquals(1, taiXe.getAssignedTrips().size(), "Tài xế phải có 1 chuyến trong lịch trình");
    }

    // ==========================================
    // 3. TEST VẬN HÀNH & SINH LỊCH (OPERATIONS & SCHEDULE)
    // ==========================================
    @Test
    public void testOperationManager() {
        System.out.println("\n--- Test Operation Manager (Sinh lịch chạy tàu) ---");

        List<Train> fleet = new ArrayList<>();
        fleet.add(new Train("T01", new LinkedList<>()));
        fleet.add(new Train("T02", new LinkedList<>()));

        List<Trip> dailySchedule = new ArrayList<>();
        OperationManager opManager = new OperationManager(fleet, dailySchedule);

        // Sinh lịch cho một Route giả định
        Route route = new Route("R1", new LinkedList<>(), new ArrayList<>(), "Line 1");
        
        // Gọi hàm sinh lịch tự động
        opManager.generateSchedule(route);
        opManager.showSchedule();

        // Logic: Có 2 tàu, mỗi tàu chạy 1 chuyến -> Phải có ít nhất 2 chuyến
        assertTrue(dailySchedule.size() >= 2, "Hệ thống phải sinh ra lịch trình cho các tàu trong đội");
    }

    // ==========================================
    // 4. TEST BẢO TRÌ (MAINTENANCE LOG)
    // ==========================================
    @Test
    public void testMaintenanceLog() {
        System.out.println("\n--- Test Maintenance Log (Bảo trì) ---");
        
        MaintenanceLog log = new MaintenanceLog(
            "LOG-001", 
            LocalDateTime.now(), 
            "Thay dầu động cơ đầu máy", 
            "5.000.000 VNĐ", 
            "COMPLETED"
        );

        assertNotNull(log.getDate());
        assertEquals("COMPLETED", log.getStatus());
        System.out.println("Log: " + log.getDescription() + " | Cost: " + log.getCost());
    }

    // ==========================================
    // 5. TEST VÉ THÁNG & ORDER (ADVANCED TICKET)
    // ==========================================
    @Test
    public void testOrderAndMonthlyTicket() {
        System.out.println("\n--- Test Order & Monthly Ticket ---");

        // 1. Test Vé tháng (MonthlyTicket)
        MonthlyTicket veThang = new MonthlyTicket(
            "M001", 200000, TicketStatus.PAID, LocalDateTime.now(), 
            null, null, "CUST-01", LocalDateTime.now().plusDays(30)
        );

        // Vé tháng luôn Valid (trừ khi hết hạn)
        Station gaBatKy = new Station("S1", "Any", null, null, null, 0, false, 0, null, 0, 0, 0, null);
        assertTrue(veThang.isValid(gaBatKy));
        
        // Vé tháng đi không bị trừ tiền
        veThang.deductBalance(50000); 

        // 2. Test Đơn hàng (Order)
        Order order = new Order("ORD-999", "CUST-01", 0, new ArrayList<>());
        
        // Thêm vé vào đơn hàng
        order.addTicket(veThang);
        order.addTicket(new SingleTicket("S001", 10000, TicketStatus.NEW, LocalDateTime.now(), null, null, null, null, false));

        // Kiểm tra tổng tiền: 200k + 10k = 210k
        assertEquals(210000, order.getTotalPrice(), "Tổng tiền đơn hàng tính sai");
        assertEquals(2, order.getTickets().size(), "Đơn hàng phải có 2 vé");
        
        System.out.println("Order Total: " + order.getTotalPrice());
    }
}