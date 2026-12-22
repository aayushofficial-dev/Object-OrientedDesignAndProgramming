package Tutorial;

import java.util.Scanner;

public class task5 {
	public static void main(String[] args) {
		try {
			Scanner scanner = new Scanner(System.in);
			
			System.out.print("Enter the first number: ");
			int first = scanner.nextInt();
			
			System.out.print("Enter the second number: ");
			int second = scanner.nextInt();
			
			System.out.println("Result: " + first / second);
			
			scanner.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
