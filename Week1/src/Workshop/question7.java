package Workshop;

import java.util.Scanner;

public class question7 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the principal amount: ");
		int principal = sc.nextInt();
		
		System.out.print("Enter the rate of interest: ");
		double rate = sc.nextInt();
		
		System.out.print("Enter the time period: ");
		int time = sc.nextInt();
		
		double simpleInterest = (principal * rate * time) / 100;
		
		System.out.println("Simple Interest on a loan: " + simpleInterest);
		
		sc.close();
	}
}
