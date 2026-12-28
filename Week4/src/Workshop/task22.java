package Workshop;

import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.File;

public class task22 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		try {
			System.out.print("Enter a filename: ");
			String filename = scanner.nextLine();
			
			File file = new File(filename);
			
			Scanner reader = new Scanner(file);
			
			while (reader.hasNextLine()) {
				System.out.println(reader.nextLine());
			}
		} catch (FileNotFoundException e) {
			System.out.println(e.getMessage());
		} finally {
			scanner.close();
		}
	}
}
