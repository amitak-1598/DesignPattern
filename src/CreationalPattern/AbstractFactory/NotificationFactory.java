package CreationalPattern.AbstractFactory;

public interface NotificationFactory {

	Message createMessage();

	Sender createSender();

}
