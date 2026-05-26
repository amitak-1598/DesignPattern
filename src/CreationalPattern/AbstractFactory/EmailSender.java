package CreationalPattern.AbstractFactory;

public class EmailSender implements Sender{

	
	public void send(Message message) {
		System.out.println("Sending via SMTP: "+message.format());
	}
}
