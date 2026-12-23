package Workshop;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class task5 {
	public static void main(String[] args) {
		// Checked Exception
		try {
			File file = new File("data.txt");
			
			Scanner scanner = new Scanner(file);
			
			System.out.println("File opened Successfully!");
			scanner.close();
		} catch (FileNotFoundException e) {
			System.out.println(e.getMessage());
		}
		
		// Unchecked Exception
		try {
			int[] numbers = {1, 2, 3};
			
			System.out.println(numbers[4]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
	}
}
