package Tutorial;

public class task4 {
	public static void main(String[] args) {
		try {
			String[] names = {
					"Pankaj Shah",
					"Aayush shah",
					"Ronash Dhakal",
					"Ronak Chaudhary",
					"Riwaj Khadka"
			};
			
			System.out.println(names); // [Ljava.lang.String;@30f39991 -- String representation
			System.out.println(names[0]);
			System.out.println(names[5]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
	}
}