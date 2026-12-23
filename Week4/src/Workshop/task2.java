package Workshop;

import java.util.Scanner;

public class task2 {
	public static void main(String[] args) {
		try {
			Scanner scanner = new Scanner(System.in);
			
			System.out.println("Enter the first number: ");
			int a = scanner.nextInt();
			
			System.out.println("Enter the second number: ");
			int b = scanner.nextInt();
			
			System.out.println("Result: " + a / b);
			scanner.close();
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		}
	}
}
