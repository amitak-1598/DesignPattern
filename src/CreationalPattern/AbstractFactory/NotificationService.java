package CreationalPattern.AbstractFactory;

public class NotificationService {

	
	private final NotificationFactory factory;
	
	public NotificationService(NotificationFactory factory) {
		this.factory=factory;
	}
	
	public void notifiy(String to , String body) {
		Message message = factory.createMessage();
		message.setContent(to, body);
		
		Sender sender = factory.createSender();
		sender.send(message);
	}
	
}
