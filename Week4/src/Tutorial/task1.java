package Tutorial;

import java.util.ArrayList;

public class task1 {
	public static void main(String[] args) {
		try {
			int a = 10;
			int b = 0;
			
			int result = a / b;
			
			System.out.println(result);
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		
		ArrayList<Integer> lst = new ArrayList<Integer>();
		
		try {
			while (true) {
				lst.add(1000);
			}
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
	}
}
