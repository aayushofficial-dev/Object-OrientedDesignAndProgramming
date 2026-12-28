package Workshop;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class task13 {
	public static void main(String[] args) {
		try (BufferedReader bReader = new BufferedReader(new FileReader("data.txt"))){
			String line;
			
			while ((line = bReader.readLine()) != null) {
				System.out.println(line);
			}
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
