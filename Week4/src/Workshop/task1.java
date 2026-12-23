package Workshop;

import java.util.ArrayList;

public class task1 {
	public static void main(String[] args) {
		// Exception 
		try {
			int a = 5;
			int b = 0;
			
			System.out.println("Result: " + a / b);
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		
		// Error
		try {
			ArrayList<Integer> lst = new ArrayList<Integer>();
			
			while (true) {
				lst.add(100);
			}
			
		} catch (OutOfMemoryError e) {
			System.out.println(e.getMessage());
		}
	}
}
