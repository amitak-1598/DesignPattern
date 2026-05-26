package CreationalPattern.AbstractFactory;

public class EmailFactory implements NotificationFactory{

	
	public Message createMessage() {
		return new EmailMessage();
	}
	
	public Sender createSender() {
		return new EmailSender();
	}
}
