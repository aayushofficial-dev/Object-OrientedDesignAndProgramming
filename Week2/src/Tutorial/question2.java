package Tutorial;

class GrandParent {
	void displayGrant() {
		System.out.println("I am Grandparent");
	}
}

class Parent extends GrandParent {
	void displayParent() {
		System.out.println("I am Parent");
	}
}

class Child extends Parent {
	void displayChild() {
		System.out.println("I am child");
	}
}

public class question2 {
	public static void main(String[] args) {
		Child child = new Child();
		child.displayGrant();
		child.displayParent();
		child.displayChild();
	}
}
