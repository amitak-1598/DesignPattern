package CreationalPattern.AbstractFactory;

public class SmsFactory implements NotificationFactory {

	
	@Override
	public Message createMessage() {
		return new SmsMessage();
	}
	
	@Override 
	public Sender createSender() {
		return new SmsSender();
	}
}
