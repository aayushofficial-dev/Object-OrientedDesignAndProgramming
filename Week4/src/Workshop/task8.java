package Workshop;

import java.util.ArrayList;

public class task8 {
	public static void main(String[] args) {
		try {
			try {
				String[] names = {
						"Pankaj Shah",
						"Aayush Shah",
						"Riwaj Khadka",
						"Ronash Dhakal",
						"Ronak Chaudhary"
				};
				
				System.out.println(names[6]);
			} catch (ArrayIndexOutOfBoundsException e) {
				System.out.println(e.getMessage());
			}
			
			ArrayList<Integer> list = new ArrayList<Integer>();
			
			while (true) {
				list.add(10000);
			}
		} catch (OutOfMemoryError e) {
			System.out.println(e.getMessage());
		}
	}
}
