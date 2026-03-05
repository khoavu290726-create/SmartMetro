package schedule;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import enu.Direction;
import enu.TripStatus;
import network.Route;
import network.TransportPoint;
import person.Customer;
import person.Driver;
import vehicle.Train;

//import metro.Enums.Direction;
//import metro.Enums.TripStatus;

public class Trip {
	private String tripID;
	private Train train;
	private LocalTime startTime;
	private LocalTime arrivedTime;
	private Direction direction;
	private Route route;
	private TripStatus status;
	private LocalDateTime actualDepartureTime;
	private LocalDateTime actualArrivalTime;
	private int currentPassengerCount;
	private List<Customer> passengers;
	private int delayTime;
	private TransportPoint currentLocation;
	private Driver driver;

	// --- Constructor ---

	public Trip(String tripID, Train train, LocalTime startTime, LocalTime arrivedTime, Direction direction,
			Route route, TripStatus status, LocalDateTime actualDepartureTime, LocalDateTime actualArrivalTime,
			int currentPassengerCount, List<Customer> passengers, int delayTime, TransportPoint currentLocation,
			Driver driver) {
		super();
		this.tripID = tripID;
		this.train = train;
		this.startTime = startTime;
		this.arrivedTime = arrivedTime;
		this.direction = direction;
		this.route = route;
		this.status = status;
		this.actualDepartureTime = actualDepartureTime;
		this.actualArrivalTime = actualArrivalTime;
		this.currentPassengerCount = currentPassengerCount;
		this.passengers = passengers;
		this.delayTime = delayTime;
		this.currentLocation = currentLocation;
		this.driver = driver;
	}
	// --- XỬ LÝ LOGIC CHÍNH ---


	/**
	 * Cập nhật trạng thái chuyến đi. Logic: Tự động ghi nhận thời gian thực tế khi
	 * trạng thái thay đổi.
	 */
	public void updateStatus(TripStatus newStatus) {
		this.status = newStatus;
		LocalDateTime now = LocalDateTime.now();

		switch (newStatus) {
		case IN_TRANSIT:
			if (this.actualDepartureTime == null) {
				this.actualDepartureTime = now;
				checkDelayOnDeparture(now);
			}
			break;

		case ARRIVED:
		case COMPLETED:
			if (this.actualArrivalTime == null) {
				this.actualArrivalTime = now;
			}
			break;

		case DELAYED:
			System.out.println("Cảnh báo: Chuyến tàu " + tripID + " đang bị trễ.");
			break;

		case CANCELLED:
			this.passengers.clear();
			this.currentPassengerCount = 0;
			break;

		default:
			break;
		}
	}

	private void checkDelayOnDeparture(LocalDateTime realDeparture) {
		LocalTime realTime = realDeparture.toLocalTime();
		if (realTime.isAfter(startTime)) {
			// Tính số phút trễ
			long diff = Duration.between(startTime, realTime).toMinutes();
			this.delayTime = (int) diff;
		}
	}

	/**
	 * Tính toán tổng thời gian di chuyển (Đơn vị: Giờ). Nếu đã hoàn thành: Tính dựa
	 * trên thực tế. Nếu chưa: Tính dựa trên lịch trình dự kiến.
	 */
	public double calTravelTime() {
		if (status == TripStatus.COMPLETED && actualDepartureTime != null && actualArrivalTime != null) {
			long minutes = Duration.between(actualDepartureTime, actualArrivalTime).toMinutes();
			return minutes / 60.0;
		} else {
			// Tính theo lịch dự kiến
			if (startTime != null && arrivedTime != null) {
				long minutes = Duration.between(startTime, arrivedTime).toMinutes();
				// Xử lý trường hợp qua đêm (nếu arrived < start) thì logic sẽ phức tạp hơn chút
				// Ở đây giả sử trong cùng ngày
				return minutes / 60.0;
			}
		}
		return 0.0;
	}

	public boolean isCompleted() {
		return this.status == TripStatus.COMPLETED;
	}

	// --- QUẢN LÝ HÀNH KHÁCH ---
	/**
	 * Thêm hành khách vào chuyến đi. Logic: Kiểm tra sức chứa (Total Seats) của Tàu
	 * trước khi thêm.
	 */
	public boolean addPassenger(Customer customer) {
		// Lấy tổng số ghế từ Train (Train lấy từ RollingStocks)
		int maxCapacity = train.getTotalOfSeats();

		if (currentPassengerCount < maxCapacity) {
			passengers.add(customer);
			currentPassengerCount++;
			return true;
		} else {
			System.out.println("Tàu đã hết chỗ! Không thể thêm hành khách.");
			return false;
		}
	}

	public void removePassenger(Customer customer) {
		if (passengers.remove(customer)) {
			currentPassengerCount--;
		}
	}

	// --- Getters & Setters ---

	public LocalTime getStartTime() {
		return startTime;
	}

	public TripStatus getStatus() {
		return status;
	}

	public int getDelayTime() {
		return delayTime;
	}

	public void setDelayTime(int delayTime) {
		this.delayTime = delayTime;
	}

	// Setter cho currentLocation (cập nhật từ GPS/StationMaster)
	public void setCurrentLocation(TransportPoint location) {
		this.currentLocation = location;
	}

	public TransportPoint getCurrentLocation() {
		return currentLocation;
	}

	public Train getTrain() {
		return this.train;
	}

	public void setDriver(Driver driver) {
		this.driver = driver;
	}

	public Driver getDriver() {
		return driver;
	}

	public LocalTime getArrivedTime() {
		// Ưu tiên 1: Nếu tàu đã đến nơi hoặc hoàn thành, lấy giờ thực tế
		if ((status == TripStatus.ARRIVED || status == TripStatus.COMPLETED) && actualArrivalTime != null) {
			// Chỉ lấy phần giờ (LocalTime), bỏ qua ngày
			return actualArrivalTime.toLocalTime();
		}

		// Ưu tiên 2: Nếu tàu chưa đến nhưng có thông báo Delay
		if (delayTime > 0) {
			// Cộng thêm số phút delay vào giờ dự kiến
			// Lưu ý: LocalTime tự động xử lý qua ngày (VD: 23:50 + 20p = 00:10)
			return arrivedTime.plusMinutes(delayTime);
		}

		// Ưu tiên 3: Trường hợp bình thường (Scheduled)
		return arrivedTime;
	}

	public void reportDelay(int minutes) {
		this.delayTime = minutes;
		this.status = TripStatus.DELAYED;
		System.out.println("Trip delayed by " + minutes + " minutes.");
	}

	// Giả lập tàu đến nơi
	public void markAsArrived() {
		this.actualArrivalTime = LocalDateTime.now();
		this.status = TripStatus.ARRIVED;
	}
}
