package service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import enu.Direction;
import enu.TripStatus;
import network.Route;
import schedule.Trip;
import vehicle.Train;

public class OperationManager {
	private List<Train> fleet;
	private List<Trip> dailySchedule;

	public OperationManager(List<Train> fleet, List<Trip> dailySchedule) {
		super();
		this.fleet = fleet;
		this.dailySchedule = dailySchedule;
	}

	// Đăng ký tàu mới vào đội tàu
    public void addTrain(Train train) {
        this.fleet.add(train);
        System.out.println("Đã thêm tàu " + train.getTrainID() + " vào đội tàu.");
    }

    /**
     * Tự động sinh lịch trình chạy tàu.
     * Logic giả lập: Mỗi tàu trong đội sẽ chạy 1 chuyến trên Route được chỉ định.
     * Giờ khởi hành cách nhau 1 tiếng.
     */
    public void generateSchedule(Route route) {
        System.out.println("Đang sinh lịch trình chạy tàu...");
        LocalTime startTime = LocalTime.of(6, 0); // Bắt đầu từ 6:00 sáng

        for (Train train : fleet) {
            // Giả sử thời gian chạy hết tuyến là 2 tiếng
            LocalTime arrivalTime = startTime.plusHours(2);

            // Tạo chuyến đi (Trip) mới
            // Lưu ý: Class Trip đã được viết ở câu hỏi trước
            String tripID = "TRIP-" + UUID.randomUUID().toString().substring(0, 5);
            Trip newTrip = new Trip(tripID, train, arrivalTime, arrivalTime, Direction.INBOUND, route, TripStatus.ARRIVED, LocalDateTime.MIN, LocalDateTime.MAX, 11, null, 0, null, null);
            dailySchedule.add(newTrip);

            // Chuyến tiếp theo khởi hành sau 1 tiếng
            startTime = startTime.plusHours(1);
        }
        System.out.println("Đã sinh xong " + dailySchedule.size() + " chuyến đi.");
    }
 // Hiển thị bảng lịch trình
    public void showSchedule() {
        System.out.println("\n=== LỊCH TRÌNH CHẠY TÀU HÀNG NGÀY ===");
        if (dailySchedule.isEmpty()) {
            System.out.println("Chưa có lịch trình nào.");
            return;
        }

        for (Trip trip : dailySchedule) {
            System.out.printf("Trip [%s] | Tàu: %s | Khởi hành: %s | Dự kiến đến: %s | Trạng thái: %s\n",
                    trip.toString(), // Giả sử Trip có hàm trả về ID
                    trip.getTrain().getTrainID(), // Cần thêm getter trong Trip để lấy TrainID
                    trip.getStartTime(),
                    trip.getArrivedTime(),
                    trip.getStatus());
        }
        System.out.println("========================================\n");
    }
 // Getter cho fleet (nếu cần)
    public List<Train> getFleet() { return fleet; }
    public List<Trip> getDailySchedule() { return dailySchedule; }
}
