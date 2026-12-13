package tutorial;

class BankAccount {
	private int accountNumber;
	private double balance;
	
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	public int getAccountNumber() {
		return accountNumber;
	}
	
	public void setBalance(double balance) {
		if (balance > 0) {
			this.balance = balance;
		}
	}
	
	public double getbalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
		} else {
			System.out.println("Insufficient balance.");
		}
	}
	
	public void withdraw(double amount) {
		if (amount > 0 && amount <= balance) {
			balance -= amount;
		} else {
			System.out.println("Insufficient balance");
		}
	}
}

public class Task1 {
	public static void main(String[] args) {
		BankAccount bank = new BankAccount();
		
		bank.setAccountNumber(101);
		bank.setBalance(0);
		
		bank.deposit(5000);
		bank.withdraw(2599);
		
		System.out.println(bank.getAccountNumber());
		System.out.println(bank.getbalance());
	}
}
