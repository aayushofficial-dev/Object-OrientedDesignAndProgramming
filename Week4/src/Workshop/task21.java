package Workshop;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class task21 {
	public static void main(String[] args) {
		BufferedReader br = null;
		
		try {
			br = new BufferedReader(new FileReader("data.txt"));
			
			String line;
			
			while ((line = br.readLine()) != null) {
				System.out.println(line);
			}
		} catch (IOException e) {
			System.out.println(e.getMessage());
		} finally {
			try {
				if (br != null) {
					br.close();
					System.out.println("File closed successfully!");
				}
			} catch (IOException e) {
				System.out.println("Error closing file.");
			}
		}
	}
}
