package Tutorial;


class Person {
	String name = "Aayush Shah";
	int age = 19;
}

class Employee extends Person {
	int employeeId = 101;
	
	public void display() {
		System.out.println("Name:" + name);
		System.out.println("Age:" + age);
		System.out.println("EmployeeId:" + employeeId);
	}
}

public class question1 {
	public static void main(String[] args) {
		Employee e = new Employee();
		
		e.display();
	}
}
