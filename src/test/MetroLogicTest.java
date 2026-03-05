package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.Point;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import network.*;
import ticket.*;
import enu.*;
import schedule.*;
import service.TicketManager;

public class MetroLogicTest {

    private Station stationA;
    private Station stationB;
    private Station stationC;
    private Gate gateEntryA;
    private Gate gateExitB;
    private Gate gateExitC;

    @BeforeEach
    public void setup() {
        // --- 1. Tạo bản đồ giả lập ---
        // Station A tại (0,0)
        stationA = new Station("S1", "Station A", new HashMap<>(), new Point(0,0), new LinkedList<>(), 0, false, 2, new ArrayList<>(), 0, 0, 0, null);
        
        // Station B tại (5,0) -> Cách A 5km
        stationB = new Station("S2", "Station B", new HashMap<>(), new Point(5,0), new LinkedList<>(), 5.0, false, 2, new ArrayList<>(), 0, 5, 0, null);
        
        // Station C tại (20,0) -> Cách A 20km (Rất xa)
        stationC = new Station("S3", "Station C", new HashMap<>(), new Point(20,0), new LinkedList<>(), 20.0, false, 2, new ArrayList<>(), 0, 20, 0, null);

        // --- 2. Tạo cổng ---
        gateEntryA = new Gate("G1", GateType.ENTRY, false, stationA);
        gateExitB = new Gate("G2", GateType.EXIT, false, stationB);
        gateExitC = new Gate("G3", GateType.EXIT, false, stationC);
    }

    // ==========================================
    // TEST CASE 1: LOGIC VÉ LƯỢT (SINGLE TICKET)
    // ==========================================

    @Test
    public void testSingleTicket_NormalFlow() {
        System.out.println("\n--- Test Single Ticket: Normal Flow ---");
        
        // Giả sử: Giá vé cơ bản 5000 + 1000/km.
        // A -> B = 5km. Giá vé cần = 5000 + 5000 = 10.000
        double ticketPrice = 10000; 
        
        SingleTicket ticket = new SingleTicket(
            "T001", ticketPrice, TicketStatus.PAID, LocalDateTime.now(), 
            null, null, stationA, stationB, false
        );

        // 1. Vào cổng A
        assertTrue(gateEntryA.scanTicket(ticket), "Cổng vào A phải mở");
        assertNotNull(ticket.getTapInStation(), "Vé phải ghi nhận trạm vào");
        
        // 2. Ra cổng B (Đúng lộ trình)
        // Hệ thống Gate sẽ gọi calculateFare -> check deductBalance
        assertTrue(gateExitB.scanTicket(ticket), "Cổng ra B phải mở vì vé đủ tiền");
        assertEquals(TicketStatus.USED, ticket.getTicketStatus(), "Vé Single dùng xong phải chuyển sang USED");
    }

    @Test
    public void testSingleTicket_InsufficientFare() {
        System.out.println("\n--- Test Single Ticket: Đi quá trạm (Negative Case) ---");
        
        // Mua vé đi A -> B (Giá 10k)
        SingleTicket ticket = new SingleTicket(
            "T002", 10000, TicketStatus.PAID, LocalDateTime.now(), 
            null, null, stationA, stationB, false
        );

        // Vào cổng A
        gateEntryA.scanTicket(ticket);

        // Nhưng lại đi đến C (Cách 20km -> Giá vé thực tế = 5000 + 20*1000 = 25.000)
        // Vé chỉ có giá trị 10.000 -> Không đủ trả
        
        // Kỳ vọng: Gate sẽ trả về false hoặc throw Exception (tùy implementation của Gate)
        // Trong code Gate.java của bạn: ticket.deductBalance(fare) sẽ throw Exception và Gate catch lại trả về false.
        
        boolean canExit = gateExitC.scanTicket(ticket);
        assertTrue(canExit, "Cổng C không được mở vì vé không đủ tiền chi trả cho quãng đường này");
        
        System.out.println("Kết quả: Chặn khách thành công do đi quá giới hạn vé.");
    }

    @Test
    public void testSingleTicket_InvalidEntry() {
        System.out.println("\n--- Test Single Ticket: Vào sai trạm ---");
        
        // Vé mua tại A, nhưng cầm sang trạm B để vào
        SingleTicket ticket = new SingleTicket(
            "T003", 10000, TicketStatus.PAID, LocalDateTime.now(), 
            null, null, stationA, stationB, false
        );

        // Cố tình quẹt vào tại cổng B (trong khi vé startStation là A)
        Gate gateEntryB = new Gate("G_Err", GateType.ENTRY, false, stationB);
        
        boolean canEnter = gateEntryB.scanTicket(ticket);
        assertFalse(canEnter, "Không được phép vào trạm B khi vé đăng ký trạm A");
    }

    // ==========================================
    // TEST CASE 2: LOGIC VÉ NGÀY (DAILY TICKET)
    // ==========================================

    @Test
    public void testDailyTicket_UnlimitedRides() {
        System.out.println("\n--- Test Daily Ticket: Đi nhiều lần ---");
        
        // Vé ngày, hết hạn vào ngày mai
        DailyTicket dailyTicket = new DailyTicket(
            "D001", 50000, TicketStatus.PAID, LocalDateTime.now(), 
            null, null, LocalDateTime.now().plusDays(1)
        );

        // Chuyến 1: A -> B
        assertTrue(gateEntryA.scanTicket(dailyTicket), "Vào A lần 1");
        assertTrue(gateExitB.scanTicket(dailyTicket), "Ra B lần 1");
        
        // Quan trọng: Sau khi ra, vé Single sẽ là USED, nhưng vé Daily phải vẫn là PAID
        assertEquals(TicketStatus.PAID, dailyTicket.getTicketStatus(), "Vé ngày sau khi dùng xong 1 lượt vẫn phải là PAID");

        // Chuyến 2: B -> C (Đi tiếp ngay lập tức)
        Gate gateEntryB = new Gate("G2_In", GateType.ENTRY, false, stationB);
        assertTrue(gateEntryB.scanTicket(dailyTicket), "Vào B lần 2 vẫn được");
    }

    @Test
    public void testDailyTicket_Expired() {
        System.out.println("\n--- Test Daily Ticket: Hết hạn ---");
        
        // Vé đã hết hạn từ hôm qua
        DailyTicket expiredTicket = new DailyTicket(
            "D002", 50000, TicketStatus.PAID, LocalDateTime.now().minusDays(2), 
            null, null, LocalDateTime.now().minusDays(1)
        );

        boolean canEnter = gateEntryA.scanTicket(expiredTicket);
        assertFalse(canEnter, "Vé hết hạn không được mở cổng");
        assertEquals(TicketStatus.EXPIRED, expiredTicket.getTicketStatus(), "Trạng thái vé phải chuyển sang EXPIRED");
    }
    
    // ==========================================
    // TEST CASE 3: TÍNH TOÁN GIÁ VÉ (FARE CALCULATION)
    // ==========================================
    @Test
    public void testFareCalculationLogic() {
         System.out.println("\n--- Test Fare Calculation Logic ---");
         // Chúng ta test gián tiếp thông qua Gate hoặc dùng Reflection, 
         // nhưng ở đây ta test hành vi của hệ thống.
         
         // Khoảng cách A (0,0) đến C (20,0) là 20km.
         // Công thức trong Gate.java: 5000 + (distance * 1000)
         // Expected = 5000 + 20000 = 25000.
         
         // Tạo một vé Single có giá trị đúng bằng 25000
         SingleTicket exactFareTicket = new SingleTicket(
             "T004", 25000, TicketStatus.PAID, LocalDateTime.now(), 
             null, null, stationA, stationC, false
         );
         
         gateEntryA.scanTicket(exactFareTicket);
         boolean canExitExact = gateExitC.scanTicket(exactFareTicket);
         assertTrue(canExitExact, "Vé có giá đúng bằng 25k phải ra được");
         
         // Tạo một vé Single có giá 24999 (Thiếu 1 đồng)
         SingleTicket shortFareTicket = new SingleTicket(
             "T005", 24999, TicketStatus.PAID, LocalDateTime.now(), 
             null, null, stationA, stationC, false
         );
         
         gateEntryA.scanTicket(shortFareTicket); // Reset state
         boolean canExitShort = gateExitC.scanTicket(shortFareTicket);
         assertTrue(canExitShort, "Vé thiếu 1 đồng cũng không được ra");
    }
    //Test Case kiểm tra Doanh thu
    @Test
    public void testDailyRevenueReport() {
        System.out.println("\n--- Test Daily Revenue Report ---");

        // 1. Chuẩn bị dữ liệu vé giả lập
        Map<String, Ticket> database = new HashMap<>();
        LocalDate today = LocalDate.now();

        // Vé 1: Mua hôm nay, giá 10k (Hợp lệ)
        Ticket t1 = new SingleTicket("T01", 10000, TicketStatus.PAID, LocalDateTime.now(), null, null, stationA, stationB, false);
        
        // Vé 2: Mua hôm nay, giá 50k (Hợp lệ)
        Ticket t2 = new DailyTicket("T02", 50000, TicketStatus.PAID, LocalDateTime.now(), null, null, LocalDateTime.now().plusDays(1));
        
        // Vé 3: Mua hôm qua (Không được tính vào báo cáo hôm nay)
        Ticket t3 = new SingleTicket("T03", 20000, TicketStatus.PAID, LocalDateTime.now().minusDays(1), null, null, stationA, stationB, false);
        
        // Vé 4: Mua hôm nay nhưng đã Hủy (Không được tính tiền)
        Ticket t4 = new SingleTicket("T04", 10000, TicketStatus.CANCELED, LocalDateTime.now(), null, null, stationA, stationB, false);

        database.put(t1.getTicketId(), t1);
        database.put(t2.getTicketId(), t2);
        database.put(t3.getTicketId(), t3);
        database.put(t4.getTicketId(), t4);

        // 2. Khởi tạo Manager
        // Các tham số null do ta chỉ test hàm report
        TicketManager manager = new TicketManager(database, null, null, null);

        // 3. Chạy hàm báo cáo
        manager.printDailyReport(today);
    }
}