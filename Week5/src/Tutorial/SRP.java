package Tutorial;

class Order {
	void placeOrder() {
		System.out.println("Order placed Successfully!");
	}
}

class  BillCalculator {
	void calculateBill() {
		System.out.println("Total Bill: Rs.1000");
	}
}

class ReceiptPrinter {
	void printReceipt() {
		System.out.println("Printing customer receipt....");
	}
}
public class SRP {
	public static void main(String[] args) {
		Order order = new Order();
		order.placeOrder();
		
		BillCalculator billCalculator = new BillCalculator();
		billCalculator.calculateBill();
		
		ReceiptPrinter receiptPrinter = new ReceiptPrinter();
		receiptPrinter.printReceipt();
	}
}
