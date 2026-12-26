package Workshop;

import Tutorial.AgeException;

public class task10 {
	public static void setAge(int age) throws AgeException {
		if (age < 0) {
			throw new AgeException();
		} else {
			System.out.println("Age is valid!");
		}
	}
	
	public static void main(String[] args) {
		try {
			setAge(-10);
		} catch (AgeException e) {
			System.out.println(e.getMessage());
		}
	}
}
