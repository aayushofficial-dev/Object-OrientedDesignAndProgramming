package Workshop;

import java.util.Scanner;

public class task6 {
	
	public static void setNum(int num) throws NegNumExcpetion {
		if (num < 18) {
			throw new NegNumExcpetion();
		} else {
			System.out.println("You are eligible.");
		}
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter the number: ");
			int num = sc.nextInt();
			
			setNum(num);			
		} catch (NegNumExcpetion e) {
			System.out.println(e.getMessage());
		}
		sc.close();
	}
}
