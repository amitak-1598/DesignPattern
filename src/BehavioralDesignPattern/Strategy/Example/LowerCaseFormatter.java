package BehavioralDesignPattern.Strategy.Example;

public class LowerCaseFormatter implements TextFormatter {
	
	
	public String format(String text) {
		return text.toLowerCase();
	}
}
