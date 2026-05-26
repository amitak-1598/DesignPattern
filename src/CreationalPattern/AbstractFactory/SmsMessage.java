package CreationalPattern.AbstractFactory;

public class SmsMessage implements Message {

	private String to;
	private String body;
	
	public void setContent(String to ,String body) {
		this.to=to;
		this.body=body.length()>160 ? body.substring(0,160):body;
	}
	
	
	public String format() {
		return "SMS to " + to + ": "+body;
	}
}
