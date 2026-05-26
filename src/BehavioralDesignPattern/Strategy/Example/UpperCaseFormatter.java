package BehavioralDesignPattern.Strategy.Example;

public class UpperCaseFormatter implements TextFormatter {
	public String format(String text) {
		return text.toUpperCase();
	}
}
