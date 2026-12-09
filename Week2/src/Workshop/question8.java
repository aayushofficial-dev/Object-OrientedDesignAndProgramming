package Workshop;

abstract class Appliance {
	void turnOn() {
		System.out.println("Turn on");
	}
	
	abstract void operate();
}

class WashingMachine extends Appliance {
	@Override
	public void operate() {
		System.out.println("Implementation of abstract method");
	}
}

public class question8 {
	public static void main(String[] args) {
		WashingMachine wm = new WashingMachine();
		wm.turnOn();
		wm.operate();
	}
}
