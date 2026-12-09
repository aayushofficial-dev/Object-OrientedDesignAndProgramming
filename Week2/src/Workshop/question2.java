package Workshop;

class Person {
	void displayInfo() {
		System.out.println("Aayush");
	}
}

class Employee extends Person {
	void displayRole() {
		System.out.println("Student");
	}
}

class Manager extends Employee {
	void displayDepartment() {
		System.out.println("IT");
	}
}

public class question2 {
	public static void main(String[] args) {
		Manager m = new Manager();
		
		m.displayInfo();
		m.displayRole();
		m.displayDepartment();
	}
}
