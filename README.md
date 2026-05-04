MỤC LỤC
1.	Chương 1: Tổng quan Đề tài
2.	Chương 2: Ứng dụng Cấu trúc Dữ liệu & Giải thuật (Quan trọng)
3.	Chương 3: Thiết kế Hệ thống (OOP Design)
4.	Chương 4: Kiểm thử & Đánh giá
5.	Chương 5: Hướng dẫn Cài đặt & Demo
6.	Kết luận

CHƯƠNG 1: TỔNG QUAN ĐỀ TÀI
1.1. Giới thiệu
Hệ thống giao thông công cộng hiện đại đòi hỏi khả năng xử lý phức tạp như tìm đường đa phương thức, tính giá vé linh hoạt và quản lý vận hành thời gian thực. Đồ án này xây dựng một hệ thống mô phỏng quản lý Metro (Tàu điện) kết hợp Xe buýt bằng ngôn ngữ Java.
1.2. Mục tiêu đồ án
•	Xây dựng hệ thống quản lý vé (Vé lượt, Vé tháng) và kiểm soát cổng ra vào.
•	Ứng dụng các Cấu trúc dữ liệu (List, Map, Queue, Graph...) để tối ưu hóa việc lưu trữ và truy xuất.
•	Cài đặt Thuật toán tìm đường ngắn nhất giữa các ga.

CHƯƠNG 2: ỨNG DỤNG CẤU TRÚC DỮ LIỆU & GIẢI THUẬT
(Đây là phần quan trọng nhất để giảng viên chấm điểm, nhóm đã áp dụng lý thuyết vào thực tế như sau)
2.1. Danh sách liên kết (LinkedList)
•	Vị trí sử dụng: Class Train.java, Route.java.
•	Lý do lựa chọn:
o	Đoàn tàu (Train): Một đoàn tàu bao gồm đầu máy và các toa xe nối tiếp nhau. LinkedList<RollingStock> mô phỏng chính xác tính chất vật lý của tàu: các toa nối đuôi nhau, việc thêm/bớt toa ở đầu hoặc cuối diễn ra thường xuyên khi bảo trì.
o	Tuyến đường (Route): Một tuyến bao gồm các đoạn đường (Section) nối tiếp. Sử dụng LinkedList giúp duyệt tuần tự từ ga đầu đến ga cuối dễ dàng.
2.2. Bảng băm (HashMap)
•	Vị trí sử dụng: Class MetroNetwork.java, TicketManager.java.
•	Lý do lựa chọn:
o	Quản lý Ga (stations): Sử dụng Map<String, Station> để lưu danh sách ga. Khi cần tìm thông tin một ga theo ID (ví dụ: "S1"), độ phức tạp là O(1), nhanh hơn nhiều so với duyệt List (O(n)).
o	Quản lý Vé (ticketData): Hệ thống cần tra cứu trạng thái vé ngay lập tức khi khách quẹt thẻ. HashMap đảm bảo tốc độ truy xuất cực nhanh.
2.3. Hàng đợi (Queue)
•	Vị trí sử dụng: Class Station.java.
•	Lý do lựa chọn:
o	Dòng hành khách (passengerQueue): Mô phỏng hàng người chờ tàu. Nguyên lý FIFO (First In First Out) đảm bảo người đến trước được phục vụ trước.
2.4. Hàng đợi ưu tiên (PriorityQueue)
•	Vị trí sử dụng: Class RoutePlanner.java.
•	Lý do lựa chọn:
o	Phục vụ thuật toán tìm đường (A* / Dijkstra). PriorityQueue giúp luôn lấy ra nút (Node) có chi phí di chuyển thấp nhất để duyệt tiếp, tối ưu hóa hiệu suất tìm kiếm.
2.5. Đồ thị (Graph) & Thuật toán Tìm đường
•	Mô hình hóa: Hệ thống giao thông được xem là một đồ thị có hướng trọng số.
o	Đỉnh (Vertex): Các Ga (Station) và Trạm Bus (BusStop).
o	Cạnh (Edge): Các đoạn đường (Section) nối giữa 2 điểm.
o	Trọng số (Weight): Khoảng cách (km) hoặc Thời gian di chuyển.
•	Giải thuật: Sử dụng thuật toán tìm kiếm đường đi ngắn nhất (tương tự Dijkstra) để gợi ý lộ trình cho hành khách đi từ điểm A đến điểm B, có thể bao gồm việc chuyển tuyến từ Metro sang Bus.

CHƯƠNG 3: THIẾT KẾ HỆ THỐNG (OOP)
Hệ thống tuân thủ nghiêm ngặt các nguyên lý Hướng đối tượng:
1.	Tính Kế thừa (Inheritance):
a.	Station và BusStop kế thừa từ TransportPoint -> Giúp thuật toán tìm đường chạy chung trên một kiểu dữ liệu.
b.	SingleTicket, MonthlyTicket kế thừa từ Ticket (Abstract).
2.	Tính Đa hình (Polymorphism):
a.	Phương thức isValid() và deductBalance() hoạt động khác nhau tùy loại vé.
b.	Ví dụ: SingleTicket bị trừ tiền khi đi, trong khi MonthlyTicket không bị trừ số dư.
3.	Tính Đóng gói (Encapsulation):
Các thuộc tính quan trọng như balance (số dư), password đều được để private và truy cập qua Getter/Setter/Methods nghiệp vụ.

CHƯƠNG 4: KIỂM THỬ & ĐÁNH GIÁ
Nhóm áp dụng phương pháp Kiểm thử tự động (Automated Testing) sử dụng thư viện JUnit 5 thay vì nhập liệu thủ công, chia làm 3 cấp độ:
4.1. Kịch bản Demo (Scenario Testing) - File MetroSystemTest.java
•	Nội dung: Mô phỏng hành khách:
o	Khách  (Trần Văn Đức): Sử dụng Vé lượt, đi quá trạm quy định -> Kết quả: Hệ thống cảnh báo, yêu cầu thanh toán phụ phí.
4.2. Kiểm thử Logic (Unit Testing) - File MetroLogicTest.java
•	Nội dung: Kiểm tra các trường hợp biên (Edge Cases):
o	Thẻ hết tiền -> Cổng chặn.
o	Vé hết hạn -> Cổng chặn.
o	Tính toán giá vé lũy tiến theo km.
o	Tổng hợp doanh thu trong ngày
4.3. Kiểm thử Vận hành (System Testing) - File MetroOperationsTest.java
•	Nội dung: Kiểm tra các chức năng backend:
o	Lắp ráp toa tàu (addRollingStock).
o	Phân công tài xế (Driver assignment).
o	Tự động sinh lịch chạy tàu.

CHƯƠNG 5: HƯỚNG DẪN CÀI ĐẶT & DEMO
Bước 1: Chuẩn bị môi trường
1.	Mở Project bằng IntelliJ IDEA hoặc Eclipse.
2.	Đảm bảo thư mục src (Source code) và test (Test code) đã được cấu hình đúng.
3.	Add thư viện JUnit 5.8.1 (hoặc mới hơn) vào Classpath.
Bước 2: Chạy Demo Kịch bản Khách hàng (Quan trọng nhất)
•	Mục đích: Xem luồng đi của hành khách và dòng tiền.
•	Thao tác: Mở file test/MetroSystemTest.java → Chuột phải chọn Run.
•	Quan sát: Cửa sổ Console sẽ hiện ra biên lai chi tiết: "Trần Văn Đức check-in tại Bến Thành... Số dư còn lại...".
Bước 3: Chạy Demo Báo cáo Doanh thu
•	Mục đích: Xem khả năng thống kê tiền vé (Sử dụng Map và Loop).
•	Thao tác: Mở file test/MetroLogicTest.java → Tìm hàm testDailyRevenueReport → Chọn Run.
•	Quan sát: Console hiện bảng tổng kết: "Tổng số vé bán ra: X vé. Tổng doanh thu: Y VNĐ".
Bước 4: Chạy Demo Vận hành Hệ thống
•	Mục đích: Xem cách hệ thống quản lý tàu và nhân viên (Sử dụng LinkedList).
•	Thao tác: Mở file test/MetroOperationsTest.java → Chuột phải chọn Run.
•	Quan sát: Console hiện log: "Đã nối đầu máy LOCO-01 vào tàu... Đã phân công tài xế ...".

