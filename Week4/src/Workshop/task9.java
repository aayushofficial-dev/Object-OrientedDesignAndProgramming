package Workshop;

import java.util.Scanner;

public class task9 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		try {
			System.out.print("Enter the number: ");
			int num = scanner.nextInt();
			
			if (num < 0) {
				throw new IllegalArgumentException("Number cannot be less than zero.");
			} else {
				System.out.println(num);
			}
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		finally {
			scanner.close();
		}
	}
}
