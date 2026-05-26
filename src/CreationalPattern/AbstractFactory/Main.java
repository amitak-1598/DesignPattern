package CreationalPattern.AbstractFactory;

public class Main {

	
	public static void main(String[] args) {
		
		System.out.println("=== Email Notification ====");
		
		NotificationService emailService = new NotificationService(new EmailFactory());
		
		emailService.notifiy("alice@example.com","Your order has been shipped!");
		
		System.out.println();
		
		System.out.println("=== SMS Notification ===");
		
		NotificationService smsService = new NotificationService(new SmsFactory());
		smsService.notifiy("+1-555-0123", "Your order has been shipped!");
		
		
	}
}
