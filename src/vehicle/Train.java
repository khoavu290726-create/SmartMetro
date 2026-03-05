package vehicle;

import java.util.LinkedList;
import java.util.List;

public class Train {
	private String trainID;
    // Sử dụng LinkedList như trong sơ đồ UML
    private LinkedList<RollingStock> rollingStocks;

    

	public Train(String trainID, LinkedList<RollingStock> rollingStocks) {
		super();
		this.trainID = trainID;
		this.rollingStocks = rollingStocks;
	}

	// Logic: Thêm toa tàu hoặc đầu máy vào đoàn tàu
	public void addRollingStock(RollingStock stock) {
		this.rollingStocks.add(stock);
		System.out.println("Attached " + stock.getClass().getSimpleName() + " " + stock.getId() + " to Train " + trainID);
	}
	
	public int getTotalOfSeats() {
        int totalSeats = 0;
        for (RollingStock r : rollingStocks) {
            if (r instanceof Carriage) {
                // Ép kiểu về Carriage để lấy số ghế
                totalSeats += ((Carriage) r).getNumberOfSeats();
            }
        }
        return totalSeats;
    }

	public String getTrainID() {
        return trainID;
    }
	@Override
    public String toString() {
        return "Train " + trainID + " (Total Seats: " + getTotalOfSeats() + ")";
    }
}
