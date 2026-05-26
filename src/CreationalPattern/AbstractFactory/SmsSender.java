package CreationalPattern.AbstractFactory;

public class SmsSender implements Sender{

	
	public void send(Message message) {
		System.out.println("Sending via carrier API: "+message.format());
	}
}
