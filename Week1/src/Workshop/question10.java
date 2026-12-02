package Workshop;

import java.util.Scanner;

public class question10 {
	public static void main(String[] args ) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the quantity of items: ");
		int quantity = sc.nextInt();
		
		System.out.print("Enter the price per item: ");
		double price = sc.nextDouble();
		
		double totalCost = quantity * price;
		
		System.out.println("Total cost: " + totalCost);
		
		sc.close();
	}
}
