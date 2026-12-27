package Tutorial;

interface Notification {
	void send(String message);
}

class EmailNotification implements Notification {
	public void send(String message) {
		System.out.println("Email: " + message);
	}
}

class SMSNotification implements Notification {
	public void send(String message) {
		System.out.println("SMS: " + message);
	}
}

class College {
	private Notification notification;
	
	College(Notification notification) {
		this.notification = notification;
	}
	
	void notifyStudent() {
		System.out.println("Your class starts at 7 AM.");
	}
}

public class DependencyInjection {
	public static void main(String[] args) {
		College c1 = new College(new EmailNotification());
		c1.notifyStudent();
		
		College c2 = new College(new SMSNotification());
		c2.notifyStudent();
	}
}
