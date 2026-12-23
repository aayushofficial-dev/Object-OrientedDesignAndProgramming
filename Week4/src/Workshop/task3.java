package Workshop;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class task3 {
	public static void main(String[] args) {
		// 1. Throwable --> Parent class of all Exception and Errors
		
		// 2. Exception 
		// Checked Exception: FileNotFoundException
		try {
			File file = new File("example.txt");
			
			Scanner scanner = new Scanner(file);
			
			System.out.println("File opened successfully!");
			
			scanner.close();
		} catch (FileNotFoundException e) {
			System.out.println(e.getMessage());
		}
		
		// 3. Runtime Exception 
		// Unchecked Exception: ArithmeticException
		try {
			int a = 5;
			int b = 0;
			
			System.out.println("Result: " + a /b);
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		
		// ArrayIndexOutOfBoundsException
		try {
			int[] num = {1, 2, 3};
			System.out.println(num[5]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		
		// 4. Error
		// OutOFMemory Error
		
		try {
			ArrayList<Integer> lst = new ArrayList<Integer>();
			
			while (true) {
				lst.add(1000);
			}
		} catch (OutOfMemoryError e) {
			System.out.println(e.getMessage());
		}
	}
}
