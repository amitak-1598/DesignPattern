package CreationalPattern.AbstractFactory;

public class EmailMessage implements Message {

	private String to;
	private String body;

	public void setContent(String to, String body) {
		this.to = to;
		this.body = body;
	}

	public String format() {
		return "Email to <" + to + ">: " + body;
	}

}
