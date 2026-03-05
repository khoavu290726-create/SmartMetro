package ticket;

import java.time.LocalDateTime;

import enu.TransactionType;

public class Transaction {
	private String transactionID;
	private double amount;
	private LocalDateTime timestamp;
	private TransactionType type;
	private String description;

	public Transaction(String transactionID, double amount, LocalDateTime timestamp, TransactionType type,
			String description) {
		super();
		this.transactionID = transactionID;
		this.amount = amount;
		this.timestamp = timestamp;
		this.type = type;
		this.description = description;
	}

	// Getters
	public String getTransactionID() {
		return transactionID;
	}

	public double getAmount() {
		return amount;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public TransactionType getType() {
		return type;
	}

	public String getDescription() {
		return description;
	}
}
