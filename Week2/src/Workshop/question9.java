package Workshop;

interface Runnable {
	void run();
}

class Car2 implements Runnable{
	@Override
	public void run() {
		System.out.println("Car is running");
	}
}

public class question9 {
	public static void main(String[] args) {
		Car2 c = new Car2();
		
		c.run();
	}
}
