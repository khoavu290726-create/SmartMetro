package ticket;

import enu.Status;

public class SmartCard {
	private double balance;

	public SmartCard(double balance) {
		super();
		this.balance = balance;
	}
	// Nạp tiền
    public void topUp(double amount) {
        this.balance += amount;
        System.out.println("Nạp thành công " + amount + ". Số dư mới: " + balance);
    }
 // Logic Trừ tiền trực tiếp vào tài khoản thẻ
    public void deduct(double amount) throws Exception {
        if (this.balance < amount) {
            throw new Exception("Số dư thẻ không đủ (Còn: " + balance + ", Cần: " + amount + ")");
        }
        this.balance -= amount;
        System.out.println("Đã trừ " + amount + " từ thẻ. Số dư còn lại: " + balance);
    }
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public void setStatus(Status active) {
		// TODO Auto-generated method stub	
	}



    


	

}
