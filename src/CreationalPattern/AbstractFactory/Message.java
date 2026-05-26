package CreationalPattern.AbstractFactory;

public interface Message {
	void setContent(String to, String body);

	String format();
}
