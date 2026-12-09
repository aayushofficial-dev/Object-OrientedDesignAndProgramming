package Workshop;

interface A {
	default void show() {
		System.out.println("For A");
	}
}

interface B {
	default void show() {
		System.out.println("For B");
	}
}

class C implements A, B {
	@Override
	public void show() {
		A.super.show();
		B.super.show();
	}
}

public class question12 {
	public static void main(String[] args) {
		C obj = new C();
		
		obj.show();
	}
}
