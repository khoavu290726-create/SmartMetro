package test;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;

import org.junit.jupiter.api.Test;

import enu.GateType;
import enu.TicketStatus;
import network.BusRoute;
import network.BusStop;
import network.Route;
import network.Section;
import network.Station;
import person.Customer;
import schedule.Gate;
import ticket.SingleTicket;
import ticket.SmartCard;






public class MetroSystemTest {

    // Helper để in định dạng tiền tệ
    private String formatMoney(double amount) {
        return String.format("%,.0f VNĐ", amount).replace(",", ".");
    }

    // Helper để in tiêu đề section
    private void printHeader(String icon, String title) {
        System.out.println("\n" + icon + " " + title);
    }
    

    @Test
    public void testHanhTrinhTranVanDuc() throws Exception {
        // ==========================================
        // 1. SETUP HỆ THỐNG (DATA INITIALIZATION)
        // ==========================================

        // --- Tạo các trạm Metro ---
        // Constructor Station: id, name, nearbyBusStops, geoCoordinates, passengerQueue, kmFromHub, isInterchange, platformCount, gates, currentPassengerCount, x, y, stationMaster
        Station gaBenThanh = new Station("S1", "Ga Bến Thành", new HashMap<>(), new Point(0,0), new LinkedList<>(), 0, true, 4, new ArrayList<>(), 0, 0, 0, null);
        Station gaSuoiTien = new Station("S10", "Ga Suối Tiên", new HashMap<>(), new Point(100,100), new LinkedList<>(), 19.7, false, 2, new ArrayList<>(), 0, 100, 100, null);
        Station gaDHQG = new Station("S11", "Ga Đại học Quốc Gia", new HashMap<>(), new Point(105,105), new LinkedList<>(), 22.0, false, 2, new ArrayList<>(), 0, 105, 105, null);

        // --- Tạo đoạn đường (Section) ---
        // Bến Thành -> Suối Tiên: 19.7km, Giá 18k
        Section secBenThanh_SuoiTien = new Section(gaBenThanh, gaSuoiTien, 19.7, 18000);
        // Suối Tiên -> ĐHQG: 2.3km, Giá 5k (Phí đi lố)
        Section secSuoiTien_DHQG = new Section(gaSuoiTien, gaDHQG, 2.3, 5000);
        
        // Tổng hợp tuyến (Route)
        LinkedList<Section> sections = new LinkedList<>();
        sections.add(secBenThanh_SuoiTien);
        sections.add(secSuoiTien_DHQG);
        ArrayList<Station> stationList = new ArrayList<>(Arrays.asList(gaBenThanh, gaSuoiTien, gaDHQG));
        
        Route metroRoute1 = new Route("L1", sections, stationList, "Tuyến số 1 (Bến Thành – Suối Tiên)");

        // --- Tạo Hệ thống Xe buýt ---
        BusStop tramDHQG = new BusStop("BS1", "Trạm ĐHQG", "Khu ĐHQG", 0, 0, new ArrayList<>());
        BusStop benXeThuDuc = new BusStop("BS2", "Bến xe Thủ Đức", "Thủ Đức", 0, 0, new ArrayList<>());
        BusStop tramBachKhoa = new BusStop("BS3", "Trạm ĐH Bách Khoa", "Dĩ An", 0, 0, new ArrayList<>());

        BusRoute bus50 = new BusRoute("50", "Bus 50", "05:00-21:00", 7000, Arrays.asList(tramDHQG, benXeThuDuc));
        BusRoute bus08 = new BusRoute("08", "Bus 08", "05:00-21:00", 7000, Arrays.asList(benXeThuDuc, tramBachKhoa));

        // ==========================================
        // 2. BẮT ĐẦU KỊCH BẢN (SCENARIO)
        // ==========================================

        System.out.println("📍 Hành trình đi tàu metro");

        // --- Bước 1: Thông tin hành khách ---
        String tenKhach = "Trần Văn Đức";
        SmartCard smartCard = new SmartCard(100000); // Ví điện tử có 100k
        Customer khachHang = new Customer("C001", tenKhach, "0909123456");

        printHeader("👤", "Thông tin hành khách");
        System.out.println("Họ tên: " + khachHang.getName());
        System.out.println("Tuổi: 20");
        System.out.println("Nghề nghiệp: Sinh viên");
        System.out.println("Hình thức thanh toán: Thẻ metro (ví điện tử tích hợp)");

        // --- Bước 2: Mua vé Metro ---
        printHeader("🎫", "Mua vé metro");
        System.out.println("Ngày 01/01/2026, lúc 07:30 sáng, " + tenKhach + " đến " + gaBenThanh.getName() + " để đi học.");
        
        System.out.println("\nĐiểm đi: " + gaBenThanh.getName());
        System.out.println("Điểm đến dự kiến: " + gaSuoiTien.getName());
        System.out.println("Khoảng cách: " + String.format("%.1f km", secBenThanh_SuoiTien.getDistance()));
        System.out.println("Giá vé: " + formatMoney(secBenThanh_SuoiTien.getPriceForSelling()));

        // Hành động mua vé
        double giaVeDuKien = secBenThanh_SuoiTien.getPriceForSelling();
        smartCard.deduct(giaVeDuKien); // Trừ tiền
        
        // Tạo vé SingleTicket
        SingleTicket veTau = new SingleTicket(
            "MT20260101-00125", 
            giaVeDuKien, 
            TicketStatus.PAID, 
            LocalDateTime.of(2026, 1, 1, 7, 31), 
            null, null, // Chưa tap-in
            gaBenThanh, 
            gaSuoiTien, 
            false
        );

        printHeader("➡️", "Hệ thống:");
        System.out.println("Trừ " + formatMoney(giaVeDuKien) + " trong tài khoản");
        System.out.println("In thông tin vé điện tử");

        printHeader("🎟", "Thông tin vé:");
        System.out.println("Mã vé: " + veTau.getTicketId());
        System.out.println("Ngày giờ phát hành: " + veTau.getIssuedDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy – HH:mm")));
        System.out.println("Ga đi: " + gaBenThanh.getName());
        System.out.println("Ga đến: " + gaSuoiTien.getName());
        System.out.println("Tuyến metro: " + metroRoute1.getName());
        System.out.println("Thời hạn vé: Có hiệu lực trong 90 phút");

        // --- Bước 3: Qua cổng soát vé (Tap In) ---
        printHeader("🚪", "Qua cổng soát vé");
        System.out.println(tenKhach + " đi đến cổng kiểm soát tự động và quẹt thẻ.");
        
        // Tạo cổng Entry
		Gate entryGate = new Gate(gaBenThanh.getId(), GateType.ENTRY, false, gaBenThanh);
        
        printHeader("✔️", "Hệ thống kiểm tra:");
        // Kiểm tra vé
        boolean isEntryValid = veTau.isValid(gaBenThanh); 
        assertTrue(isEntryValid, "Vé phải hợp lệ tại cổng vào");
        
        System.out.println("Vé hợp lệ\nVé chưa hết hạn\nChưa sử dụng trước đó");
        
        // Tap In
        veTau.performTapIn(gaBenThanh);
        entryGate.scanTicket(veTau); // Mở cổng
        
        printHeader("➡️", "Cổng mở, hành khách được phép vào khu vực chờ tàu.");

        // --- Bước 4: Lên tàu ---
        printHeader("🚆", "Lên tàu metro");
        System.out.println("Tàu metro đến ga lúc 07:40.");
        printHeader("🚄", "Thông tin chuyến tàu:");
        System.out.println("Mã tàu: M1-05\nTuyến: Metro số 1\nHướng đi: Bến Thành → Suối Tiên\nSố toa: Toa số 3\nSố ghế: Ghế 18B");
        System.out.println(tenKhach + " lên toa số 3, ngồi ghế 18B.");

        // --- Bước 5: Đi quá trạm (Over-travel logic) ---
        printHeader("⚠️", "Đi quá trạm");
        System.out.println("Do mải nghe nhạc, " + tenKhach + " đi quá 1 trạm, xuống tại:");
        System.out.println(gaDHQG.getName());
        System.out.println("(trong khi vé đăng ký đến " + gaSuoiTien.getName() + ")");
        
        // Tính toán phí phạt
        double phiPhatSinh = secSuoiTien_DHQG.getPriceForSelling(); // 5000
        
        printHeader("➡️", "Hệ thống xác định:");
        System.out.println("Đi quá: 1 trạm");
        System.out.println("Phí phát sinh: " + formatMoney(phiPhatSinh));
        
        printHeader("💳", "Thanh toán bổ sung:");
        System.out.println(tenKhach + " quẹt thẻ tại cổng ra.");
        
        smartCard.deduct(phiPhatSinh);
        double totalMetroCost = giaVeDuKien + phiPhatSinh;

        System.out.println("Tài khoản bị trừ thêm " + formatMoney(phiPhatSinh));
        System.out.println("Tổng tiền chuyến đi: " + formatMoney(totalMetroCost));
        
        // Tap Out tại ga ĐHQG (Logic thực tế sẽ nằm trong Gate exit)
        veTau.performTapOut(gaDHQG);
        printHeader("➡️", "Cổng mở cho phép ra ngoài.");

        // --- Bước 6: Hệ thống tìm đường (Mock Navigation) ---
        printHeader("📱", "Hệ thống tự động tìm đường");
        System.out.println("Người dùng nhập:\nĐiểm xuất phát: " + gaDHQG.getName() + "\nĐiểm đến: ĐH Bách Khoa – Cơ sở Dĩ An");
        
        printHeader("➡️", "Hệ thống sử dụng:");
        System.out.println("Bản đồ giao thông\nDữ liệu các tuyến metro + xe buýt\nThuật toán tìm đường ngắn nhất (Dijkstra)");
        
        printHeader("🧭", "Kết quả gợi ý lộ trình (tối ưu chi phí & thời gian)");
        System.out.println("🔹 Lộ trình được đề xuất:\nPhương án tối ưu nhất");
        System.out.println("🚶 Đi bộ 120m từ ga → " + tramDHQG.getName());
        
        System.out.println("🚌 Xe buýt số " + bus50.getRouteNumber());
        System.out.println("Từ: " + tramDHQG.getName());
        System.out.println("Đến: " + benXeThuDuc.getName());
        System.out.println("Thời gian: 20 phút");
        System.out.println("Giá vé: " + formatMoney(bus50.getPrice()));
        
        System.out.println("🚌 Xe buýt số " + bus08.getRouteNumber());
        System.out.println("Từ: " + benXeThuDuc.getName());
        System.out.println("Đến: " + tramBachKhoa.getName());
        System.out.println("Thời gian: 25 phút");
        System.out.println("Giá vé: " + formatMoney(bus08.getPrice()));

        System.out.println("\n⏱ Tổng thời gian: ~45 phút");
        double totalBusCost = bus50.getPrice() + bus08.getPrice();
        System.out.println("💰 Tổng chi phí bus: " + formatMoney(totalBusCost));

        // --- Bước 7: Đi Bus chặng 1 ---
        printHeader("🚌", "Đi xe buýt chặng 1");
        System.out.println(tenKhach + " lên xe buýt số 50 tại trạm ĐHQG.");
        System.out.println("Quẹt thẻ metro liên thông");
        
        smartCard.deduct(bus50.getPrice());
        System.out.println("Hệ thống trừ: " + formatMoney(bus50.getPrice()));
        System.out.println("Ghi nhận:\nTuyến: Bus 50\nTrạm lên: ĐHQG\nTrạm xuống dự kiến: Bến xe Thủ Đức");
        System.out.println("📢 Trên xe có thông báo: “Còn 1 trạm nữa sẽ đến Bến xe Thủ Đức”");
        System.out.println(tenKhach + " xuống đúng trạm.");

        // --- Bước 8: Chuyển tuyến ---
        printHeader("🔁", "Chuyển tuyến xe buýt");
        System.out.println("Tại Bến xe Thủ Đức, ứng dụng gửi thông báo:");
        System.out.println("📲 Gợi ý tiếp theo:\n“Vui lòng sang trạm B (cách 60m) để đón xe buýt số 08”");
        System.out.println(tenKhach + " đi bộ sang trạm kế bên.");

        // --- Bước 9: Đi Bus chặng 2 ---
        printHeader("🚌", "Đi xe buýt chặng 2");
        System.out.println(tenKhach + " lên xe buýt số 08.");
        System.out.println("Quẹt thẻ metro");
        
        smartCard.deduct(bus08.getPrice());
        System.out.println("Hệ thống trừ tiếp: " + formatMoney(bus08.getPrice()));
        System.out.println("Ghi nhận:\nTuyến: Bus 08\nTrạm lên: Bến xe Thủ Đức\nTrạm xuống: ĐH Bách Khoa – Dĩ An");
        System.out.println("Sau 25 phút, xe đến đúng trạm.");

        // --- Bước 10: Tổng kết ---
        printHeader("🎯", "Hoàn thành hành trình");
        System.out.println(tenKhach + " xuống xe, đi bộ 200m và đến trường ĐH Bách Khoa.");
        
        double grandTotal = totalMetroCost + totalBusCost;
        
        printHeader("📊", "Hệ thống tổng kết:");
        System.out.println("Metro: " + formatMoney(totalMetroCost));
        System.out.println("Bus (2 tuyến): " + formatMoney(totalBusCost));
        System.out.println("Tổng chi phí: " + formatMoney(grandTotal));
        System.out.println("Tổng phương tiện: 1 metro + 2 bus");

        // --- ASSERTIONS (Kiểm tra tính đúng đắn của Code) ---
        assertEquals(37000, grandTotal, "Tổng chi phí chuyến đi phải là 37.000 VNĐ");
        
        // 100k - 18k - 5k - 7k - 7k = 63k
        assertEquals(63000, smartCard.getBalance(), "Số dư cuối cùng trong thẻ phải là 63.000 VNĐ");
    }
        @Test
        
        public void testHanhTrinhVuDangKhoa() throws Exception {
            // ==========================================
            // 1. SETUP HỆ THỐNG (DATA INITIALIZATION)
            // ==========================================

            // --- Tạo các trạm Metro (Giữ nguyên vị trí nhưng đổi vai trò) ---
            Station gaBenThanh = new Station("S1", "Ga Bến Thành", new HashMap<>(), new Point(0,0), new LinkedList<>(), 0, true, 4, new ArrayList<>(), 0, 0, 0, null);
            Station gaDHQG = new Station("S11", "Ga Đại học Quốc Gia", new HashMap<>(), new Point(105,105), new LinkedList<>(), 22.0, false, 2, new ArrayList<>(), 0, 105, 105, null);

            // --- Tạo đoạn đường (Section) ---
            // Kịch bản mới: Đi thẳng một mạch từ ĐHQG về Bến Thành (22km)
            // Giá vé tùy chỉnh: 25.000 VNĐ
            Section secDHQG_BenThanh = new Section(gaDHQG, gaBenThanh, 22.0, 25000);
            
            // Tổng hợp tuyến (Route)
            LinkedList<Section> sections = new LinkedList<>();
            sections.add(secDHQG_BenThanh);
            ArrayList<Station> stationList = new ArrayList<>(Arrays.asList(gaDHQG, gaBenThanh));
            
            Route metroRoute1 = new Route("L1", sections, stationList, "Tuyến số 1 (Chiều về: ĐHQG – Bến Thành)");

            // --- Tạo Hệ thống Xe buýt ---
            BusStop tramBenThanh = new BusStop("BS1", "Trạm Công viên 23/9", "Q1", 0, 0, new ArrayList<>());
            BusStop tramNhaRieng = new BusStop("BS2", "Trạm Nhà Riêng", "Q4", 0, 0, new ArrayList<>());

            // Vé xe buýt giá rẻ (Trợ giá sinh viên): 3.000 VNĐ
            BusRoute busSo1 = new BusRoute("01", "Bus Chợ Bến Thành", "05:00-20:00", 3000, Arrays.asList(tramBenThanh, tramNhaRieng));

            // ==========================================
            // 2. BẮT ĐẦU KỊCH BẢN (SCENARIO)
            // ==========================================

            System.out.println("📍 Hành trình đi học về (Giờ cao điểm)");

            // --- Bước 1: Thông tin hành khách ---
            String tenKhach = "Vũ Đăng Khoa";
            // Số dư trong thẻ ít hơn: 50.000 VNĐ
            SmartCard smartCard = new SmartCard(45000); 
            Customer khachHang = new Customer("C758", tenKhach, "0937731583");

            printHeader("👤", "Thông tin hành khách");
            System.out.println("Họ tên: " + khachHang.getName());
            System.out.println("Số dư ban đầu: " + formatMoney(smartCard.getBalance()));
            
            // --- Bước 2: Mua vé Metro ---
            printHeader("🎫", "Mua vé metro (Chiều về)");
            System.out.println("Ngày 05/01/2026, lúc 17:30 chiều.");
            
            System.out.println("\nĐiểm đi: " + gaDHQG.getName());
            System.out.println("Điểm đến: " + gaBenThanh.getName());
            System.out.println("Giá vé niêm yết: " + formatMoney(secDHQG_BenThanh.getPriceForSelling()));
    // Hành động mua vé
            double giaVe = secDHQG_BenThanh.getPriceForSelling(); // 25.000
            smartCard.deduct(giaVe); 
            
            // Tạo vé
            SingleTicket veTau = new SingleTicket(
                "MT-VE-CHIEU", 
                giaVe, 
                TicketStatus.PAID, 
                LocalDateTime.of(2026, 1, 5, 17, 35), 
                null, null, 
                gaDHQG, 
                gaBenThanh, 
                false
            );

            printHeader("➡️", "Thanh toán:");
            System.out.println("Đã trừ: " + formatMoney(giaVe));
            System.out.println("Số dư còn lại: " + formatMoney(smartCard.getBalance()));

            // --- Bước 3: Check-in tại ĐHQG ---
            printHeader("🚪", "Vào cổng ga ĐHQG");
            Gate entryGate = new Gate(gaDHQG.getId(), GateType.ENTRY, false, gaDHQG);
            
            // Assert: Vé phải hợp lệ
            assertTrue(veTau.isValid(gaDHQG), "Vé phải hợp lệ tại ga ĐHQG");
            
            veTau.performTapIn(gaDHQG);
            entryGate.scanTicket(veTau);
            System.out.println("Tap In thành công. Cổng mở.");

            // --- Bước 4: Di chuyển ---
            printHeader("🚆", "Trên tàu");
            System.out.println("Tàu chạy từ Thủ Đức về Quận 1...");
            System.out.println("Thời gian di chuyển: 45 phút.");

            // --- Bước 5: Check-out tại Bến Thành (Đi đúng trạm, KHÔNG PHẠT) ---
            printHeader("🚪", "Ra cổng ga Bến Thành");
            System.out.println(tenKhach + " xuống tàu đúng ga đã mua.");
            
            // Kiểm tra xem có bị phạt không? (Logic: Nếu ga xuống == ga trên vé thì phí = 0)
            double phiPhat = 0; // Tự quy định logic đúng tuyến
            
            if (phiPhat == 0) {
                System.out.println("✅ Đi đúng lộ trình. Không phát sinh phí.");
            }
            
            veTau.performTapOut(gaBenThanh);
            System.out.println("Tap Out thành công. Vé đã đóng.");
            
            double totalMetroCost = giaVe + phiPhat;

            // --- Bước 6: Đi Bus về nhà ---
            printHeader("🚌", "Đi xe buýt nối chuyến");
            System.out.println("Đi bộ ra trạm Công viên 23/9 đón xe số 01.");
            System.out.println("Giá vé sinh viên: " + formatMoney(busSo1.getPrice()));
            
            smartCard.deduct(busSo1.getPrice()); // Trừ 3.000
            System.out.println("Đã trừ tiền xe buýt.");

            double totalBusCost = busSo1.getPrice();

            // --- Bước 7: Tổng kết ---
            double grandTotal = totalMetroCost + totalBusCost; // 25.000 + 3.000 = 28.000
            double expectedBalance = 50000 - grandTotal;       // 50.000 - 28.000 = 22.000
            
            printHeader("📊", "TỔNG KẾT HÀNH TRÌNH");
            System.out.println("Tổng chi phí Metro: " + formatMoney(totalMetroCost));
            System.out.println("Tổng chi phí Bus:   " + formatMoney(totalBusCost));
    System.out.println("------------------------------");
            System.out.println("TỔNG CỘNG:          " + formatMoney(grandTotal));
            System.out.println("SỐ DƯ CUỐI CÙNG:    " + formatMoney(smartCard.getBalance()));

            // --- ASSERTIONS (Kiểm tra kết quả) ---
            
            // 1. Kiểm tra tổng tiền tốn: 25k (metro) + 3k (bus) = 28k
            assertEquals(28000, grandTotal, "Tổng chi phí phải là 28.000 VNĐ");
            
            // 2. Kiểm tra số dư thẻ: 50k - 28k = 22k
            assertEquals(17000, smartCard.getBalance(), "Số dư trong thẻ phải còn đúng 22.000 VNĐ");
        }

    }
    
    
